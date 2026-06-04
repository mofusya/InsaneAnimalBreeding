package net.mofusya.insane_animal_breeding;

import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(InsaneAnimalBreeding.MOD_ID)
public class InsaneAnimalBreeding
{
    public static final String MOD_ID = "insane_animal_breeding";
    private static final Logger LOGGER = LogUtils.getLogger();

    public InsaneAnimalBreeding()
    {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();


        MinecraftForge.EVENT_BUS.register(this);
    }
}
