package com.example.multitool;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.block.Block;

public class MultitoolMod implements ModInitializer {
    private static final TagKey<Block> MINEABLE = TagKey.create(Registries.BLOCK,
            Identifier.fromNamespaceAndPath("multitool", "mineable"));

    @Override
    public void onInitialize() {
        register("wooden", ToolMaterial.WOOD);
        register("stone", ToolMaterial.STONE);
        register("copper", ToolMaterial.COPPER);
        register("iron", ToolMaterial.IRON);
        register("golden", ToolMaterial.GOLD);
        register("diamond", ToolMaterial.DIAMOND);
        register("netherite", ToolMaterial.NETHERITE);
    }

    private static void register(String name, ToolMaterial material) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM,
                Identifier.fromNamespaceAndPath("multitool", name + "_multitool"));
        Item.Properties properties = new Item.Properties().setId(key)
                .tool(material, MINEABLE, 3.0F, -2.4F, 5.0F)
                .component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
        if (material == ToolMaterial.NETHERITE) {
            properties.fireResistant();
        }
        Item item = Registry.register(BuiltInRegistries.ITEM, key, new MultitoolItem(properties));
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
                .register(entries -> entries.accept(item));
    }
}
