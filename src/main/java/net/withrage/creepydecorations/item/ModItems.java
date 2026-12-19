package net.withrage.creepydecorations.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.withrage.creepydecorations.CreepyDecorations;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(Registries.ITEM, CreepyDecorations.MOD_ID);

    public static void register(IEventBus eventBus) {
            ITEMS.register(eventBus);
    }

}
