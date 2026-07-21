package dev.rbn.phenomena.index;

import dev.rbn.phenomena.Phenomena;
import dev.rbn.phenomena.content.items.entropy.EntropyItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

import java.util.function.Function;

public class AllItems {
    public static void register(){

    }

    public static final Item ENTROPY = register("entropy", EntropyItem::new, new Item.Properties().stacksTo(1).sword(ToolMaterial.NETHERITE, 3, -2.4F));

    public static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Phenomena.MOD_ID, name));
        T item = itemFactory.apply(settings.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return item;
    }
}