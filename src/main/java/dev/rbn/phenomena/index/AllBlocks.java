package dev.rbn.phenomena.index;

import dev.rbn.phenomena.Phenomena;
import dev.rbn.phenomena.content.blocks.FungiMouldBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

@SuppressWarnings("deprecation")
public class AllBlocks {
    public static void register(){}

    public static final Block MOULD = register("mould", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.MUD).noOcclusion(), true);
    public static final Block MOULD_SURFACE = register("mould_surface", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.MUD).noOcclusion(), true);
    public static final Block MILDEW = register("mildew", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.TUFF), true);

    public static final Block FUNGI_MOULD = register("fungi_mould", FungiMouldBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS).noOcclusion().forceSolidOff(), true);

    private static Block register(String name, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties, boolean shouldRegisterItem) {
        ResourceKey<Block> blockKey = keyOfBlock(name);
        Block block = blockFactory.apply(properties.setId(blockKey));

        if (shouldRegisterItem) {
            ResourceKey<Item> itemKey = keyOfItem(name);
            BlockItem blockItem = new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix());
            Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);
        }

        return Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
    }

    private static ResourceKey<Block> keyOfBlock(String name) {
        return ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Phenomena.MOD_ID, name));
    }

    private static ResourceKey<Item> keyOfItem(String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Phenomena.MOD_ID, name));
    }
}
