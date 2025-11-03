package net.alminoris.aestheticstorage.menu;

import net.alminoris.aestheticstorage.AestheticStorage;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, AestheticStorage.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<CabinetMenu>> CABINET_MENU =
            MENUS.register("cabinet_menu", () -> IMenuTypeExtension.create(CabinetMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<CupboardMenu>> CUPBOARD_MENU =
            MENUS.register("cupboard_menu", () -> IMenuTypeExtension.create(CupboardMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<HalfcabinetMenu>> HALFCABINET_MENU =
            MENUS.register("halfcabinet_menu", () -> IMenuTypeExtension.create(HalfcabinetMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<HalfcupboardMenu>> HALFCUPBOARD_MENU =
            MENUS.register("halfcupboard_menu", () -> IMenuTypeExtension.create(HalfcupboardMenu::new));

    public static void register(IEventBus eventBus) {
        MENUS.register(eventBus);
    }
}