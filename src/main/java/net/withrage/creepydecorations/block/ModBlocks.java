package net.withrage.creepydecorations.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.withrage.creepydecorations.CreepyDecorations;
import net.withrage.creepydecorations.item.ModItems;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, CreepyDecorations.MOD_ID);

    public static final DeferredHolder<Block, Block> HAUNTED_PUMPKIN = registerBlock("haunted_pumpkin", () -> new HauntedPumpkin(BlockBehaviour.Properties.of()
            .noOcclusion().strength(1.3f).sound(SoundType.STEM).lightLevel(state -> 10)));

    public static final DeferredHolder<Block, Block> BROKEN_DOLL = registerBlock("broken_doll", () -> new BrokenDoll(BlockBehaviour.Properties.of()
            .noOcclusion().strength(0.5f).sound(SoundType.WOOL)));

    public static final DeferredHolder<Block, Block> MOSSY_GRAVESTONE = registerBlock("mossy_gravestone", () -> new MossyGravestone(BlockBehaviour.Properties.of()
            .noOcclusion().strength(2.2f).sound(SoundType.DEEPSLATE)));

    public static final DeferredHolder<Block, Block> WOODEN_CROSS = registerBlock("wooden_cross", () -> new WoodenCross(BlockBehaviour.Properties.of()
            .noOcclusion().strength(1.8f).sound(SoundType.WOOD)));

    public static final DeferredHolder<Block, Block> LEG_SHACKLE = registerBlock("leg_shackle", () -> new LegShackle(BlockBehaviour.Properties.of()
            .noOcclusion().strength(3f).sound(SoundType.CHAIN)));

    public static final DeferredHolder<Block, Block> EMERGING_HAND = registerBlock("emerging_hand", () -> new EmergingHand(BlockBehaviour.Properties.of()
            .noOcclusion().strength(0.5f).sound(SoundType.MUD)));

    private static <T extends Block> DeferredHolder<Block, T> registerBlock(String name, Supplier<T> blockSupplier) {
        DeferredHolder<Block, T> block = ModBlocks.BLOCKS.register(name, blockSupplier);
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
