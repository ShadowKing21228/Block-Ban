package net.shadowking21.blockban;

import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.shadowking21.blockban.config.JsonConfigProvider;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(BlockBan.MODID)
public class BlockBan {

    public static final String MODID = "blockban";

    private static final Logger LOGGER = LogUtils.getLogger();

    public BlockBan() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        JsonConfigProvider.init();
    }
}
