package net.shadowking21.blockban.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.minecraftforge.fml.loading.FMLPaths;

import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class JsonConfigProvider {

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    private static final String configFileName = "blockban_common.json";

    private static final Path configPath = Paths.get(FMLPaths.GAMEDIR.get().toAbsolutePath().toString(), "config", configFileName);

    public static ConfigModel configData;

    public static void init()
    {
        if (!configPath.toFile().exists())
            createDefaultConfig();

        try (Reader reader = Files.newBufferedReader(configPath, StandardCharsets.UTF_8)) {
            configData = gson.fromJson(reader, ConfigModel.class);

            if (configData.blackList().isEmpty())
                throw new IllegalArgumentException("BlockBan config is empty and cannot be readed");

        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
    private static void createDefaultConfig() {

        Map<String, String> defaultBlacklist = new HashMap<>();
        defaultBlacklist.put("modid:replaceableblock1", "modid:newblock1");
        defaultBlacklist.put("modid:replaceableblock2", "modid:newblock2");

        ConfigModel defaultModel = new ConfigModel(defaultBlacklist);

        try (Writer writer = Files.newBufferedWriter(configPath, StandardCharsets.UTF_8)) {
            gson.toJson(defaultModel, writer);
        }
        catch (IOException e) {
            throw new RuntimeException("Не удалось создать дефолтный конфиг", e);
        }
    }
}
