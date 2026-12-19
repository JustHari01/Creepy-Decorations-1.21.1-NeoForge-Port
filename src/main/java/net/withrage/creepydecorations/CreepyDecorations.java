package net.withrage.creepydecorations;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.withrage.creepydecorations.block.ModBlocks;
import net.withrage.creepydecorations.item.ModItems;
import net.withrage.creepydecorations.item.ModCreativeModeTabs;
@Mod(CreepyDecorations.MOD_ID)
public class CreepyDecorations {
 public static final String MOD_ID="creepydecorations";
 public CreepyDecorations(IEventBus bus) { ModBlocks.register(bus); ModItems.register(bus); ModCreativeModeTabs.register(bus); }
}
