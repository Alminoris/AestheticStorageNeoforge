package net.alminoris.aestheticstorage;

import net.alminoris.aestheticstorage.block.entity.ModBlockEntities;
import net.alminoris.aestheticstorage.block.entity.renderer.CabinetBlockEntityRenderer;
import net.alminoris.aestheticstorage.block.entity.renderer.CupboardBlockEntityRenderer;
import net.alminoris.aestheticstorage.block.entity.renderer.HalfcabinetBlockEntityRenderer;
import net.alminoris.aestheticstorage.block.entity.renderer.HalfcupboardBlockEntityRenderer;
import net.alminoris.aestheticstorage.menu.*;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = AestheticStorage.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = AestheticStorage.MOD_ID, value = Dist.CLIENT)
public class AestheticStorageClient
{
    public AestheticStorageClient(ModContainer container)
    {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event)
    {
        BlockEntityRenderers.register(ModBlockEntities.CABINET_BLOCK_ENTITY.get(), CabinetBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.CUPBOARD_BLOCK_ENTITY.get(), CupboardBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.HALFCABINET_BLOCK_ENTITY.get(), HalfcabinetBlockEntityRenderer::new);
        BlockEntityRenderers.register(ModBlockEntities.HALFCUPBOARD_BLOCK_ENTITY.get(), HalfcupboardBlockEntityRenderer::new);
    }

    @SubscribeEvent
    public static void onRegisterScreens(RegisterMenuScreensEvent event)
    {
        event.register(ModMenus.CABINET_MENU.get(), CabinetScreen::new);
        event.register(ModMenus.CUPBOARD_MENU.get(), CupboardScreen::new);
        event.register(ModMenus.HALFCABINET_MENU.get(), HalfcabinetScreen::new);
        event.register(ModMenus.HALFCUPBOARD_MENU.get(), HalfcupboardScreen::new);
    }
}