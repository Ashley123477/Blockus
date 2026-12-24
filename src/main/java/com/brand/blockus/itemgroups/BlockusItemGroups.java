package com.brand.blockus.itemgroups;

import com.brand.blockus.Blockus;
import com.brand.blockus.itemgroups.content.BuildingBlocksGroup;
import com.brand.blockus.itemgroups.content.ColoredGroups;
import com.brand.blockus.itemgroups.content.FunctionalBlocksGroup;
import com.brand.blockus.itemgroups.content.LegacyGroup;
import com.brand.blockus.itemgroups.content.NaturalGroup;
import com.brand.blockus.registry.content.BlockusBlocks;
import com.brand.blockus.registry.content.bundles.ColoredTilesBundle;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackLinkedSet;
import net.minecraft.world.level.block.Blocks;

import java.util.Set;
import java.util.function.Consumer;

import static com.brand.blockus.registry.content.BlockusBlocks.ASPHALT;

public class BlockusItemGroups {

    public static final ResourceKey<CreativeModeTab> BLOCKUS_BUILDING_BLOCKS = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Blockus.id("blockus_building_blocks"));
    public static final ResourceKey<CreativeModeTab> BLOCKUS_COLORED_BLOCKS = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Blockus.id("blockus_colored"));
    public static final ResourceKey<CreativeModeTab> BLOCKUS_COLORED_TILES = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Blockus.id("blockus_colored_tiles"));
    public static final ResourceKey<CreativeModeTab> BLOCKUS_NATURAL = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Blockus.id("blockus_natural"));
    public static final ResourceKey<CreativeModeTab> BLOCKUS_FUNCTIONAL_BLOCKS = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Blockus.id("blockus_functional"));
    public static final ResourceKey<CreativeModeTab> BLOCKUS_LEGACY_BLOCKS = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Blockus.id("blockus_legacy"));
    public static Component BLOCKUS_GROUPS_TEXT = Component.literal(" (Blockus)").withStyle(ChatFormatting.DARK_AQUA);

    public static void init() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, BLOCKUS_BUILDING_BLOCKS, CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.blockus_building_blocks").append(BLOCKUS_GROUPS_TEXT))
            .icon(() -> new ItemStack(BlockusBlocks.BLAZE_BRICKS.block()))
            .displayItems(itemsOf(BuildingBlocksGroup::build))
            .build()
        );
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, BLOCKUS_COLORED_BLOCKS, CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.blockus_colored").append(BLOCKUS_GROUPS_TEXT))
            .icon(() -> new ItemStack(ASPHALT.colorMap().get(DyeColor.LIME).block()))
            .withTabsBefore(BLOCKUS_BUILDING_BLOCKS)
            .displayItems(itemsOf(ColoredGroups::build))
            .build()
        );
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, BLOCKUS_COLORED_TILES, CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.blockus_colored_tiles").append(BLOCKUS_GROUPS_TEXT))
            .icon(() -> new ItemStack(ColoredTilesBundle.get(Blocks.RED_CONCRETE, Blocks.BLUE_CONCRETE).block()))
            .withTabsBefore(BLOCKUS_COLORED_BLOCKS)
            .displayItems(itemsOf(ColoredGroups::buildTiles))
            .build()
        );
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, BLOCKUS_NATURAL, CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.blockus_natural").append(BLOCKUS_GROUPS_TEXT))
            .icon(() -> new ItemStack(BlockusBlocks.WHITE_OAK_SAPLING))
            .withTabsBefore(BLOCKUS_COLORED_TILES)
            .displayItems(itemsOf(NaturalGroup::build))
            .build()
        );
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, BLOCKUS_FUNCTIONAL_BLOCKS, CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.blockus_functional").append(BLOCKUS_GROUPS_TEXT))
            .icon(() -> new ItemStack(BlockusBlocks.REDSTONE_LANTERN))
            .withTabsBefore(BLOCKUS_NATURAL)
            .displayItems(itemsOf(FunctionalBlocksGroup::build))
            .build()
        );
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, BLOCKUS_LEGACY_BLOCKS, CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.blockus_legacy").append(BLOCKUS_GROUPS_TEXT))
            .icon(() -> new ItemStack(BlockusBlocks.LEGACY_BRICKS))
            .withTabsBefore(BLOCKUS_FUNCTIONAL_BLOCKS)
            .displayItems(itemsOf(LegacyGroup::build))
            .build()
        );
    }

    // some blocks are listed twice in a group, and a tab can only take each item once
    private static CreativeModeTab.DisplayItemsGenerator itemsOf(Consumer<CreativeModeTab.Output> group) {
        return (parameters, entries) -> {
            Set<ItemStack> added = ItemStackLinkedSet.createTypeAndComponentsSet();
            group.accept((stack, visibility) -> {
                if (added.add(stack)) {
                    entries.accept(stack, visibility);
                }
            });
        };
    }
}
