package com.brand.blockus.datagen.providers;

import com.brand.blockus.Blockus;
import com.brand.blockus.itemgroups.BlockusItemGroups;
import com.brand.blockus.registry.content.BlockusBlocks;
import com.brand.blockus.registry.content.BlockusEntities;
import com.brand.blockus.registry.content.BlockusItems;
import com.brand.blockus.registry.content.bundles.*;
import com.brand.blockus.registry.effect.BlockusEffects;
import com.brand.blockus.registry.gamerule.BlockusGamerules;
import com.brand.blockus.utils.helper.WoodMaps;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.LanguageProvider;

import java.util.Arrays;
import java.util.stream.Collectors;

public class BlockusLangEnProvider extends LanguageProvider {
    public BlockusLangEnProvider(PackOutput output) {
        super(output, Blockus.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {

        add(BlockusEffects.ASPHALT_SPRINT.value(), "Asphalt Sprint");
        addTab(BlockusItemGroups.BLOCKUS_BUILDING_BLOCKS, "Building Blocks");
        addTab(BlockusItemGroups.BLOCKUS_COLORED_BLOCKS, "Colored Blocks");
        addTab(BlockusItemGroups.BLOCKUS_COLORED_TILES, "Colored Tiles");
        addTab(BlockusItemGroups.BLOCKUS_NATURAL, "Natural");
        addTab(BlockusItemGroups.BLOCKUS_FUNCTIONAL_BLOCKS, "Functional Blocks");
        addTab(BlockusItemGroups.BLOCKUS_LEGACY_BLOCKS, "Legacy Blocks");
        add("blockitem.blockus.when_stepped_on", "When stepped on:");
        add("blockitem.blockus.legacy", "Legacy");
        add(BlockusGamerules.BLOCKUS_CATEGORY.getDescriptionId().toLanguageKey("gamerule.category"), "Blockus");
        add(BlockusGamerules.ENABLE_ASPHALT_SPRINT.getDescriptionId(), "Enable Asphalt Sprint");

        // Blaze
        addBssw(BlockusBlocks.BLAZE_BRICKS, "Blaze Bricks");
        add(BlockusBlocks.BLAZE_PILLAR, "Blaze Brick Pillar");
        add(BlockusBlocks.BLAZE_LANTERN, "Blaze Lantern");

        // Sandstone
        addBssw(BlockusBlocks.ROUGH_SANDSTONE, "Rough Sandstone");
        addBssw(BlockusBlocks.SANDSTONE_BRICKS, "Sandstone Bricks");
        addBssw(BlockusBlocks.SMALL_SANDSTONE_BRICKS, "Small Sandstone Bricks");
        add(BlockusBlocks.SANDSTONE_PILLAR, "Sandstone Pillar");
        addBssw(BlockusBlocks.ROUGH_RED_SANDSTONE, "Rough Red Sandstone");
        addBssw(BlockusBlocks.RED_SANDSTONE_BRICKS, "Red Sandstone Bricks");
        addBssw(BlockusBlocks.SMALL_RED_SANDSTONE_BRICKS, "Small Red Sandstone Bricks");
        add(BlockusBlocks.RED_SANDSTONE_PILLAR, "Red Sandstone Pillar");
        addBssw(BlockusBlocks.SOUL_SANDSTONE, "Soul Sandstone");
        addBssw(BlockusBlocks.SMOOTH_SOUL_SANDSTONE, "Smooth Soul Sandstone");
        addBssw(BlockusBlocks.ROUGH_SOUL_SANDSTONE, "Rough Soul Sandstone");
        addBssw(BlockusBlocks.SOUL_SANDSTONE_BRICKS, "Soul Sandstone Bricks");
        addBssw(BlockusBlocks.SMALL_SOUL_SANDSTONE_BRICKS, "Small Soul Sandstone Bricks");
        add(BlockusBlocks.CUT_SOUL_SANDSTONE, "Cut Soul Sandstone");
        add(BlockusBlocks.CUT_SOUL_SANDSTONE_SLAB, "Cut Soul Sandstone Slab");
        add(BlockusBlocks.CHISELED_SOUL_SANDSTONE, "Chiseled Soul Sandstone");
        add(BlockusBlocks.SOUL_SANDSTONE_PILLAR, "Soul Sandstone Pillar");
        add(BlockusBlocks.LAPIS_DECORATED_SANDSTONE, "Lapis-Decorated Sandstone");
        add(BlockusBlocks.LAPIS_DECORATED_RED_SANDSTONE, "Lapis-Decorated Red Sandstone");
        add(BlockusBlocks.LAPIS_DECORATED_SOUL_SANDSTONE, "Lapis-Decorated Soul Sandstone");
        add(BlockusBlocks.GOLD_DECORATED_SANDSTONE, "Gold-Decorated Sandstone");
        add(BlockusBlocks.GOLD_DECORATED_RED_SANDSTONE, "Gold-Decorated Red Sandstone");
        add(BlockusBlocks.GOLD_DECORATED_SOUL_SANDSTONE, "Gold-Decorated Soul Sandstone");

        // Paper Blocks
        add(BlockusBlocks.PAPER_BLOCK, "Paper Block");
        add(BlockusBlocks.BURNT_PAPER_BLOCK, "Burnt Paper Block");
        add(BlockusBlocks.FRAMED_PAPER_BLOCK, "Framed Paper Block");
        add(BlockusBlocks.PAPER_WALL, "Paper Wall");
        add(BlockusBlocks.PAPER_DOOR, "Paper Door");
        add(BlockusBlocks.PAPER_TRAPDOOR, "Paper Trapdoor");
        add(BlockusBlocks.PAPER_LAMP, "Paper Lamp");

        // Stained Stone Bricks
        for (var entry : BlockusBlocks.STAINED_STONE_BRICKS.colorMap().entrySet()) {
            addBssw(entry.getValue(), name(entry.getKey().getName()) + " Stone Bricks");
        }

        // Shingles
        addBssw(BlockusBlocks.SHINGLES, "Shingles");
        for (var entry : BlockusBlocks.STAINED_SHINGLES.colorMap().entrySet()) {
            addBssw(entry.getValue(), name(entry.getKey().getName()) + " Shingles");
        }

        // Concrete
        for (var entry : BlockusBlocks.CONCRETE_BRICKS.colorMap().entrySet()) {
            addConcrete(entry.getValue(), name(entry.getKey().getName()) + " Concrete Bricks");
        }

        // Basalt
        addBssw(BlockusBlocks.ROUGH_BASALT, "Rough Basalt");
        addBssw(BlockusBlocks.POLISHED_BASALT_BRICKS, "Polished Basalt Bricks");
        add(BlockusBlocks.CRACKED_POLISHED_BASALT_BRICKS, "Cracked Polished Basalt Bricks");
        add(BlockusBlocks.POLISHED_BASALT_PILLAR, "Polished Basalt Pillar");
        add(BlockusBlocks.HERRINGBONE_POLISHED_BASALT_BRICKS, "Herringbone Polished Basalt Bricks");
        add(BlockusBlocks.CHISELED_POLISHED_BASALT, "Chiseled Polished Basalt");
        add(BlockusBlocks.POLISHED_BASALT_PRESSURE_PLATE, "Polished Basalt Pressure Plate");
        add(BlockusBlocks.POLISHED_BASALT_BUTTON, "Polished Basalt Button");

        // Prismarine
        add(BlockusBlocks.DARK_PRISMARINE_PILLAR, "Dark Prismarine Pillar");
        add(BlockusBlocks.CHISELED_DARK_PRISMARINE, "Chiseled Dark Prismarine");
        add(BlockusBlocks.PRISMARINE_PILLAR, "Prismarine Pillar");
        add(BlockusBlocks.CHISELED_PRISMARINE, "Chiseled Prismarine");
        addBssw(BlockusBlocks.PRISMARINE_TILES, "Prismarine Tiles");

        // Blackstone
        addBssw(BlockusBlocks.POLISHED_BLACKSTONE_TILES, "Polished Blackstone Tiles");
        addBssw(BlockusBlocks.CRIMSON_WARTY_BLACKSTONE_BRICKS, "Crimson Warty Blackstone Bricks");
        addBssw(BlockusBlocks.WARPED_WARTY_BLACKSTONE_BRICKS, "Warped Warty Blackstone Bricks");
        addBssw(BlockusBlocks.LAVA_POLISHED_BLACKSTONE_BRICKS, "Lava Polished Blackstone Bricks");
        add(BlockusBlocks.HERRINGBONE_POLISHED_BLACKSTONE_BRICKS, "Herringbone Polished Blackstone Bricks");
        add(BlockusBlocks.POLISHED_BLACKSTONE_PILLAR, "Polished Blackstone Pillar");
        add(BlockusBlocks.POLISHED_BLACKSTONE_CIRCULAR_PAVING, "Polished Blackstone Circular Paving");
        add(BlockusBlocks.CHISELED_LAVA_POLISHED_BLACKSTONE, "Chiseled Lava Polished Blackstone");
        add(BlockusBlocks.STURDY_BLACKSTONE, "Sturdy Blackstone");
        add(BlockusBlocks.BLACKSTONE_DOOR, "Blackstone Door");
        add(BlockusBlocks.BLACKSTONE_TRAPDOOR, "Blackstone Trapdoor");
        add(BlockusBlocks.GOLD_DECORATED_POLISHED_BLACKSTONE, "Gold-Decorated Polished Blackstone");

        // Colored Tiles
        add("block.blockus.colored_tiles", "Colored Tiles");
        for (var entry : BlockusBlocks.COLORED_TILES.colorMap().entrySet()) {
            add(entry.getValue(), name(entry.getKey().getName()) + " Colored Tiles");
        }
        add(BlockusBlocks.RAINBOW_COLORED_TILES, "Rainbow Colored Tiles");

        // Woods
        add(BlockusBlocks.WHITE_OAK_SAPLING, "White Oak Sapling");
        add(BlockusBlocks.POTTED_WHITE_OAK_SAPLING, "Potted White Oak Sapling");
        add(BlockusBlocks.WHITE_OAK_LOG, "White Oak Log");
        add(BlockusBlocks.STRIPPED_WHITE_OAK_LOG, "Stripped White Oak Log");
        add(BlockusBlocks.WHITE_OAK_WOOD, "White Oak Wood");
        add(BlockusBlocks.STRIPPED_WHITE_OAK_WOOD, "Stripped White Oak Wood");
        add(BlockusBlocks.WHITE_OAK_LEAVES, "White Oak Leaves");
        addWoodBundle(BlockusBlocks.WHITE_OAK, "White Oak Planks");
        addBoats(BlockusEntities.WHITE_OAK_BOAT, BlockusItems.WHITE_OAK_BOAT, "White Oak Boat");
        addBoats(BlockusEntities.WHITE_OAK_CHEST_BOAT, BlockusItems.WHITE_OAK_CHEST_BOAT, "White Oak Boat with Chest");
        addWoodBundle(BlockusBlocks.RAW_BAMBOO, "Raw Bamboo Planks");
        addBoats(BlockusEntities.RAW_BAMBOO_RAFT, BlockusItems.RAW_BAMBOO_RAFT, "Raw Bamboo Raft");
        addBoats(BlockusEntities.RAW_BAMBOO_CHEST_RAFT, BlockusItems.RAW_BAMBOO_CHEST_RAFT, "Raw Bamboo Raft with Chest");
        addWoodBundle(BlockusBlocks.CHARRED, "Charred Planks");
        addBoats(BlockusEntities.CHARRED_BOAT, BlockusItems.CHARRED_BOAT, "Charred Boat");
        addBoats(BlockusEntities.CHARRED_CHEST_BOAT, BlockusItems.CHARRED_CHEST_BOAT, "Charred Boat with Chest");

        // Small log
        for (var entry : BlockusBlocks.SMALL_LOGS.bundle().entrySet()) {
            String suffix = (entry.getKey().equals(WoodMaps.CRIMSON.getId()) || entry.getKey().equals(WoodMaps.WARPED.getId())) ? " Stems" : " Logs";
            add(entry.getValue(), "Small " + name(entry.getKey()) + suffix);
        }

        // Wooden Posts
        for (var entry : BlockusBlocks.WOODEN_POST.woodMap().entrySet()) {
            addWoodenPost(entry.getValue(), name(entry.getKey().getId()) + " Post");
        }

        // Mosaics
        for (var entry : BlockusBlocks.WOODEN_MOSAIC.bundle().entrySet()) {
            addBssw(entry.getValue(), name(entry.getKey()) + " Mosaic");
        }

        // Mossy Planks
        for (var entry : BlockusBlocks.MOSSY_PLANKS.bundle().entrySet()) {
            if (entry.getKey().equals(WoodMaps.CHARRED.getId())) {
                addWoodenBss(entry.getValue(), "Mossy " + name(entry.getKey()) + " Planks");
            } else {
                addBssw(entry.getValue(), "Mossy " + name(entry.getKey()) + " Planks");
            }
        }

        // Herringbone Planks
        for (var entry : BlockusBlocks.HERRINGBONE_PLANKS.bundle().entrySet()) {
            add(entry.getValue(), "Herringbone " + name(entry.getKey()) + " Planks");
        }

        // Timber Frames, Lattices & Wooden Grates
        for (var entry : BlockusBlocks.TIMBER_FRAME.woodMap().entrySet()) {
            addTimberFrame(entry.getValue(), name(entry.getKey().getId()));
        }
        add(BlockusBlocks.WOODEN_FRAME, "Wooden Frame");

        // Netherrack
        addBssw(BlockusBlocks.POLISHED_NETHERRACK, "Polished Netherrack");
        addBssw(BlockusBlocks.NETHERRACK_BRICKS, "Netherrack Bricks");

        // Stone
        addBssw(BlockusBlocks.COBBLESTONE_BRICKS, "Cobblestone Bricks");
        addBssw(BlockusBlocks.MOSSY_COBBLESTONE_BRICKS, "Mossy Cobblestone Bricks");
        add(BlockusBlocks.CHISELED_STONE, "Chiseled Stone");
        addBssw(BlockusBlocks.STONE_TILES, "Stone Tiles");
        add(BlockusBlocks.STONE_BRICK_PILLAR, "Stone Brick Pillar");
        add(BlockusBlocks.SMOOTH_STONE_STAIRS, "Smooth Stone Stairs");
        add(BlockusBlocks.HERRINGBONE_STONE_BRICKS, "Herringbone Stone Bricks");
        add(BlockusBlocks.STURDY_STONE, "Sturdy Stone");
        add(BlockusBlocks.STONE_DOOR, "Stone Door");
        add(BlockusBlocks.STONE_TRAPDOOR, "Stone Trapdoor");

        // Purpur
        addBssw(BlockusBlocks.PURPUR_BRICKS, "Purpur Bricks");
        addBssw(BlockusBlocks.SMALL_PURPUR_BRICKS, "Small Purpur Bricks");
        addBssw(BlockusBlocks.POLISHED_PURPUR, "Polished Purpur");
        addBssw(BlockusBlocks.PURPUR_SQUARES, "Purpur Squares");
        add(BlockusBlocks.PURPUR_LINES, "Purpur Lines");
        add(BlockusBlocks.CHISELED_PURPUR, "Chiseled Purpur");

        addBssw(BlockusBlocks.PHANTOM_PURPUR_BLOCK, "Phantom Purpur Block");
        addBssw(BlockusBlocks.PHANTOM_PURPUR_BRICKS, "Phantom Purpur Bricks");
        addBssw(BlockusBlocks.SMALL_PHANTOM_PURPUR_BRICKS, "Small Phantom Purpur Bricks");
        addBssw(BlockusBlocks.POLISHED_PHANTOM_PURPUR, "Polished Phantom Purpur");
        addBssw(BlockusBlocks.PHANTOM_PURPUR_SQUARES, "Phantom Purpur Squares");
        add(BlockusBlocks.CHISELED_PHANTOM_PURPUR, "Chiseled Phantom Purpur");
        add(BlockusBlocks.PHANTOM_PURPUR_PILLAR, "Phantom Purpur Pillar");
        add(BlockusBlocks.PHANTOM_PURPUR_LINES, "Phantom Purpur Lines");
        add(BlockusBlocks.PURPUR_DECORATED_END_STONE, "Purpur-Decorated End Stone");
        add(BlockusBlocks.PHANTOM_PURPUR_DECORATED_END_STONE, "Phantom Purpur-Decorated End Stone");
        addBssw(BlockusBlocks.END_TILES, "End Tiles");

        // Nether Brick
        addBssw(BlockusBlocks.NETHER_TILES, "Nether Tiles");
        add(BlockusBlocks.NETHER_BRICK_PILLAR, "Nether Brick Pillar");
        add(BlockusBlocks.RED_NETHER_BRICK_PILLAR, "Red Nether Brick Pillar");
        addBssw(BlockusBlocks.POLISHED_NETHER_BRICKS, "Polished Nether Bricks");
        addBssw(BlockusBlocks.POLISHED_RED_NETHER_BRICKS, "Polished Red Nether Bricks");
        add(BlockusBlocks.HERRINGBONE_NETHER_BRICKS, "Herringbone Nether Bricks");
        add(BlockusBlocks.HERRINGBONE_RED_NETHER_BRICKS, "Herringbone Red Nether Bricks");

        addBssw(BlockusBlocks.CHARRED_NETHER_BRICKS, "Charred Nether Bricks");
        add(BlockusBlocks.CHARRED_NETHER_BRICK_PILLAR, "Charred Nether Brick Pillar");
        addBssw(BlockusBlocks.POLISHED_CHARRED_NETHER_BRICKS, "Polished Charred Nether Bricks");
        add(BlockusBlocks.HERRINGBONE_CHARRED_NETHER_BRICKS, "Herringbone Charred Nether Bricks");

        addBssw(BlockusBlocks.TEAL_NETHER_BRICKS, "Teal Nether Bricks");
        add(BlockusBlocks.TEAL_NETHER_BRICK_PILLAR, "Teal Nether Brick Pillar");
        addBssw(BlockusBlocks.POLISHED_TEAL_NETHER_BRICKS, "Polished Teal Nether Bricks");
        add(BlockusBlocks.HERRINGBONE_TEAL_NETHER_BRICKS, "Herringbone Teal Nether Bricks");

        // Quartz
        addBssw(BlockusBlocks.QUARTZ_TILES, "Quartz Tiles");

        // Andesite, Diorite & Granite
        addBssw(BlockusBlocks.ANDESITE_BRICKS, "Andesite Bricks");
        addBssw(BlockusBlocks.DIORITE_BRICKS, "Diorite Bricks");
        addBssw(BlockusBlocks.GRANITE_BRICKS, "Granite Bricks");
        add(BlockusBlocks.CRACKED_ANDESITE_BRICKS, "Cracked Andesite Bricks");
        add(BlockusBlocks.CRACKED_DIORITE_BRICKS, "Cracked Diorite Bricks");
        add(BlockusBlocks.CRACKED_GRANITE_BRICKS, "Cracked Granite Bricks");
        add(BlockusBlocks.CHISELED_ANDESITE_BRICKS, "Chiseled Andesite Bricks");
        add(BlockusBlocks.CHISELED_DIORITE_BRICKS, "Chiseled Diorite Bricks");
        add(BlockusBlocks.CHISELED_GRANITE_BRICKS, "Chiseled Granite Bricks");
        add(BlockusBlocks.POLISHED_ANDESITE_PILLAR, "Polished Andesite Pillar");
        add(BlockusBlocks.POLISHED_DIORITE_PILLAR, "Polished Diorite Pillar");
        add(BlockusBlocks.POLISHED_GRANITE_PILLAR, "Polished Granite Pillar");
        add(BlockusBlocks.HERRINGBONE_ANDESITE_BRICKS, "Herringbone Andesite Bricks");
        add(BlockusBlocks.HERRINGBONE_DIORITE_BRICKS, "Herringbone Diorite Bricks");
        add(BlockusBlocks.HERRINGBONE_GRANITE_BRICKS, "Herringbone Granite Bricks");

        // Caution & Road Barriers
        add(BlockusBlocks.CAUTION_BLOCK, "Caution Block");
        add(BlockusBlocks.CAUTION_BARRIER, "Caution Barrier");
        add(BlockusBlocks.ROAD_BARRIER, "Road Barrier");

        // Bricks
        addBssw(BlockusBlocks.LAVA_BRICKS, "Lava Bricks");
        addBssw(BlockusBlocks.WATER_BRICKS, "Water Bricks");
        add(BlockusBlocks.CHISELED_LAVA_BRICKS, "Chiseled Lava Bricks");
        add(BlockusBlocks.CHISELED_WATER_BRICKS, "Chiseled Water Bricks");
        addBssw(BlockusBlocks.SOAKED_BRICKS, "Soaked Bricks");
        add(BlockusBlocks.HERRINGBONE_SOAKED_BRICKS, "Herringbone Soaked Bricks");
        addBssw(BlockusBlocks.SANDY_BRICKS, "Sandy Bricks");
        add(BlockusBlocks.HERRINGBONE_SANDY_BRICKS, "Herringbone Sandy Bricks");
        addBssw(BlockusBlocks.CHARRED_BRICKS, "Charred Bricks");
        add(BlockusBlocks.HERRINGBONE_CHARRED_BRICKS, "Herringbone Charred Bricks");
        addBssw(BlockusBlocks.LARGE_BRICKS, "Large Bricks");
        add(BlockusBlocks.HERRINGBONE_BRICKS, "Herringbone Bricks");
        addBssw(BlockusBlocks.HONEYCOMB_BRICKS, "Honeycomb Bricks");

        // Resin Bricks
        addBssw(BlockusBlocks.LARGE_RESIN_BRICKS, "Large Resin Bricks");
        add(BlockusBlocks.HERRINGBONE_RESIN_BRICKS, "Herringbone Resin Bricks");
        add(BlockusBlocks.RESIN_BRICK_PILLAR, "Resin Brick Pillar");


        // Glass
        add(BlockusBlocks.RAINBOW_GLASS, "Rainbow Glass");
        add(BlockusBlocks.RAINBOW_GLASS_PANE, "Rainbow Glass Pane");
        add(BlockusBlocks.BEVELED_GLASS, "Beveled Glass");
        for (var entry : BlockusBlocks.STAINED_BEVELED_GLASS.colorMap().entrySet()) {
            add(entry.getValue(), name(entry.getKey().getName()) + " Beveled Glass");
        }
        add(BlockusBlocks.RAINBOW_BEVELED_GLASS, "Rainbow Beveled Glass");
        add(BlockusBlocks.BEVELED_GLASS_PANE, "Beveled Glass Pane");
        for (var entry : BlockusBlocks.STAINED_BEVELED_GLASS_PANE.colorMap().entrySet()) {
            add(entry.getValue(), name(entry.getKey().getName()) + " Beveled Glass Pane");
        }
        add(BlockusBlocks.RAINBOW_BEVELED_GLASS_PANE, "Rainbow Beveled Glass Pane");
        add(BlockusBlocks.TINTED_BEVELED_GLASS, "Tinted Beveled Glass");

        // Magma
        addBssw(BlockusBlocks.MAGMA_BRICKS, "Magma Bricks");
        addBssw(BlockusBlocks.SMALL_MAGMA_BRICKS, "Small Magma Bricks");
        add(BlockusBlocks.CHISELED_MAGMA_BRICKS, "Chiseled Magma Bricks");
        add(BlockusBlocks.FROZEN_MAGMA_BLOCK, "Frozen Magma Block");

        // End Stone
        addBssw(BlockusBlocks.POLISHED_END_STONE, "Polished End Stone");
        addBssw(BlockusBlocks.SMALL_END_STONE_BRICKS, "Small End Stone Bricks");
        add(BlockusBlocks.CHISELED_END_STONE_BRICKS, "Chiseled End Stone Bricks");
        add(BlockusBlocks.HERRINGBONE_END_STONE_BRICKS, "Herringbone End Stone Bricks");
        add(BlockusBlocks.CRACKED_END_STONE_BRICKS, "Cracked End Stone Bricks");
        add(BlockusBlocks.END_STONE_PILLAR, "End Stone Pillar");

        // Glazed Terracotta
        for (var entry : BlockusBlocks.GLAZED_TERRACOTTA_PILLAR.colorMap().entrySet()) {
            add(entry.getValue(), name(entry.getKey().getName()) + " Glazed Terracotta Pillar");
        }

        // Asphalt
        for (var entry : BlockusBlocks.ASPHALT.colorMap().entrySet()) {
            addAsphalt(entry.getValue(), entry.getKey() == DyeColor.BLACK ? "Asphalt" : name(entry.getKey().getName()) + " Asphalt");
        }
        add(BlockusBlocks.RAINBOW_ASPHALT, "Rainbow Asphalt");

        // Obsidian
        addBssw(BlockusBlocks.OBSIDIAN_BRICKS, "Obsidian Bricks");
        addBssw(BlockusBlocks.SMALL_OBSIDIAN_BRICKS, "Small Obsidian Bricks");
        add(BlockusBlocks.CRACKED_OBSIDIAN_BRICKS, "Cracked Obsidian Bricks");
        add(BlockusBlocks.OBSIDIAN_PILLAR, "Obsidian Pillar");
        add(BlockusBlocks.OBSIDIAN_CIRCULAR_PAVING, "Obsidian Circular Paving");
        add(BlockusBlocks.OBSIDIAN_DOOR, "Obsidian Door");
        add(BlockusBlocks.OBSIDIAN_TRAPDOOR, "Obsidian Trapdoor");
        add(BlockusBlocks.OBSIDIAN_PRESSURE_PLATE, "Obsidian Pressure Plate");
        add(BlockusBlocks.GLOWING_OBSIDIAN, "Glowing Obsidian");

        // Crying Obsidian
        addBssw(BlockusBlocks.CRYING_OBSIDIAN_BRICKS, "Crying Obsidian Bricks");
        addBssw(BlockusBlocks.SMALL_CRYING_OBSIDIAN_BRICKS, "Small Crying Obsidian Bricks");
        add(BlockusBlocks.CRACKED_CRYING_OBSIDIAN_BRICKS, "Cracked Crying Obsidian Bricks");
        add(BlockusBlocks.CRYING_OBSIDIAN_PILLAR, "Crying Obsidian Pillar");
        add(BlockusBlocks.CRYING_OBSIDIAN_CIRCULAR_PAVING, "Crying Obsidian Circular Paving");
        add(BlockusBlocks.CRYING_OBSIDIAN_DOOR, "Crying Obsidian Door");
        add(BlockusBlocks.CRYING_OBSIDIAN_TRAPDOOR, "Crying Obsidian Trapdoor");

        // Limestone
        addBssw(BlockusBlocks.LIMESTONE, "Limestone");
        addBssw(BlockusBlocks.POLISHED_LIMESTONE, "Polished Limestone");
        addBssw(BlockusBlocks.LIMESTONE_BRICKS, "Limestone Bricks");
        addBssw(BlockusBlocks.SMALL_LIMESTONE_BRICKS, "Small Limestone Bricks");
        addBssw(BlockusBlocks.LIMESTONE_TILES, "Limestone Tiles");
        addBssw(BlockusBlocks.LIMESTONE_SQUARES, "Limestone Squares");
        add(BlockusBlocks.LIMESTONE_PILLAR, "Limestone Pillar");
        add(BlockusBlocks.CHISELED_LIMESTONE, "Chiseled Limestone");
        add(BlockusBlocks.CHISELED_LIMESTONE_PILLAR, "Chiseled Limestone Pillar");
        add(BlockusBlocks.CHISELED_LIMESTONE_BRICKS, "Chiseled Limestone Bricks");
        add(BlockusBlocks.LIMESTONE_LINES, "Limestone Lines");

        // Marble
        addBssw(BlockusBlocks.MARBLE, "Marble");
        addBssw(BlockusBlocks.POLISHED_MARBLE, "Polished Marble");
        addBssw(BlockusBlocks.MARBLE_BRICKS, "Marble Bricks");
        addBssw(BlockusBlocks.SMALL_MARBLE_BRICKS, "Small Marble Bricks");
        addBssw(BlockusBlocks.MARBLE_TILES, "Marble Tiles");
        addBssw(BlockusBlocks.MARBLE_SQUARES, "Marble Squares");
        add(BlockusBlocks.MARBLE_PILLAR, "Marble Pillar");
        add(BlockusBlocks.CHISELED_MARBLE, "Chiseled Marble");
        add(BlockusBlocks.CHISELED_MARBLE_PILLAR, "Chiseled Marble Pillar");
        add(BlockusBlocks.CHISELED_MARBLE_BRICKS, "Chiseled Marble Bricks");
        add(BlockusBlocks.MARBLE_LINES, "Marble Lines");

        // Bluestone
        addBssw(BlockusBlocks.BLUESTONE, "Bluestone");
        addBssw(BlockusBlocks.POLISHED_BLUESTONE, "Polished Bluestone");
        addBssw(BlockusBlocks.BLUESTONE_BRICKS, "Bluestone Bricks");
        addBssw(BlockusBlocks.SMALL_BLUESTONE_BRICKS, "Small Bluestone Bricks");
        addBssw(BlockusBlocks.BLUESTONE_TILES, "Bluestone Tiles");
        addBssw(BlockusBlocks.BLUESTONE_SQUARES, "Bluestone Squares");
        add(BlockusBlocks.BLUESTONE_PILLAR, "Bluestone Pillar");
        add(BlockusBlocks.CHISELED_BLUESTONE, "Chiseled Bluestone");
        add(BlockusBlocks.CHISELED_BLUESTONE_PILLAR, "Chiseled Bluestone Pillar");
        add(BlockusBlocks.CHISELED_BLUESTONE_BRICKS, "Chiseled Bluestone Bricks");
        add(BlockusBlocks.BLUESTONE_LINES, "Bluestone Lines");

        // Viridite
        addBssw(BlockusBlocks.VIRIDITE, "Viridite");
        addBssw(BlockusBlocks.POLISHED_VIRIDITE, "Polished Viridite");
        addBssw(BlockusBlocks.VIRIDITE_BRICKS, "Viridite Bricks");
        addBssw(BlockusBlocks.SMALL_VIRIDITE_BRICKS, "Small Viridite Bricks");
        addBssw(BlockusBlocks.VIRIDITE_TILES, "Viridite Tiles");
        addBssw(BlockusBlocks.VIRIDITE_SQUARES, "Viridite Squares");
        add(BlockusBlocks.VIRIDITE_PILLAR, "Viridite Pillar");
        add(BlockusBlocks.CHISELED_VIRIDITE, "Chiseled Viridite");
        add(BlockusBlocks.CHISELED_VIRIDITE_PILLAR, "Chiseled Viridite Pillar");
        add(BlockusBlocks.CHISELED_VIRIDITE_BRICKS, "Chiseled Viridite Bricks");
        add(BlockusBlocks.VIRIDITE_LINES, "Viridite Lines");

        // Circular Pavings
        add(BlockusBlocks.STONE_CIRCULAR_PAVING, "Stone Circular Paving");
        add(BlockusBlocks.ANDESITE_CIRCULAR_PAVING, "Andesite Circular Paving");
        add(BlockusBlocks.DIORITE_CIRCULAR_PAVING, "Diorite Circular Paving");
        add(BlockusBlocks.GRANITE_CIRCULAR_PAVING, "Granite Circular Paving");
        add(BlockusBlocks.MARBLE_CIRCULAR_PAVING, "Marble Circular Paving");
        add(BlockusBlocks.LIMESTONE_CIRCULAR_PAVING, "Limestone Circular Paving");
        add(BlockusBlocks.BLUESTONE_CIRCULAR_PAVING, "Bluestone Circular Paving");
        add(BlockusBlocks.VIRIDITE_CIRCULAR_PAVING, "Viridite Circular Paving");
        add(BlockusBlocks.QUARTZ_CIRCULAR_PAVING, "Quartz Circular Paving");
        add(BlockusBlocks.NETHERRACK_CIRCULAR_PAVING, "Netherrack Circular Paving");
        add(BlockusBlocks.POLISHED_BASALT_CIRCULAR_PAVING, "Polished Basalt Circular Paving");
        add(BlockusBlocks.PRISMARINE_CIRCULAR_PAVING, "Prismarine Circular Paving");

        // Rainbow
        add(BlockusBlocks.RAINBOW_ROSE, "Rainbow Rose");
        add(BlockusBlocks.POTTED_RAINBOW_ROSE, "Potted Rainbow Rose");
        addBssw(BlockusBlocks.RAINBOW_BRICKS, "Rainbow Bricks");
        add(BlockusBlocks.RAINBOW_PETALS, "Rainbow Petals");
        add(BlockusBlocks.RAINBOW_BLOCK, "Rainbow Block");
        add(BlockusBlocks.RAINBOW_GLOWSTONE, "Rainbow Glowstone");

        // Redstone Lamps
        add(BlockusBlocks.RAINBOW_LAMP, "Rainbow Lamp");
        add(BlockusBlocks.LIT_RAINBOW_LAMP, "Lit Rainbow Lamp");
        add(BlockusBlocks.LIT_REDSTONE_LAMP, "Lit Redstone Lamp");
        for (var entry : BlockusBlocks.STAINED_REDSTONE_LAMP.colorMap().entrySet()) {
            add(entry.getValue(), name(entry.getKey().getName()) + " Redstone Lamp");
        }
        for (var entry : BlockusBlocks.STAINED_REDSTONE_LAMP_LIT.colorMap().entrySet()) {
            add(entry.getValue(), "Lit " + name(entry.getKey().getName()) + " Redstone Lamp");
        }

        // Food Crates
        add(BlockusBlocks.COD_CRATE, "Cod Crate");
        add(BlockusBlocks.SALMON_CRATE, "Salmon Crate");
        add(BlockusBlocks.PUFFERFISH_CRATE, "Pufferfish Crate");
        add(BlockusBlocks.TROPICAL_FISH_CRATE, "Tropical Fish Crate");
        add(BlockusBlocks.APPLE_CRATE, "Apple Crate");
        add(BlockusBlocks.GOLDEN_APPLE_CRATE, "Golden Apple Crate");
        add(BlockusBlocks.POTATO_CRATE, "Potato Crate");
        add(BlockusBlocks.CARROT_CRATE, "Carrot Crate");
        add(BlockusBlocks.GOLDEN_CARROT_CRATE, "Golden Carrot Crate");
        add(BlockusBlocks.BEETROOT_CRATE, "Beetroot Crate");
        add(BlockusBlocks.SWEET_BERRIES_CRATE, "Sweet Berries Crate");
        add(BlockusBlocks.GLOW_BERRIES_CRATE, "Glow Berries Crate");
        add(BlockusBlocks.BREAD_BOX, "Bread Box");

        // Hedges
        add(BlockusBlocks.OAK_HEDGE, "Oak Hedge");
        add(BlockusBlocks.SPRUCE_HEDGE, "Spruce Hedge");
        add(BlockusBlocks.BIRCH_HEDGE, "Birch Hedge");
        add(BlockusBlocks.JUNGLE_HEDGE, "Jungle Hedge");
        add(BlockusBlocks.ACACIA_HEDGE, "Acacia Hedge");
        add(BlockusBlocks.DARK_OAK_HEDGE, "Dark Oak Hedge");
        add(BlockusBlocks.MANGROVE_HEDGE, "Mangrove Hedge");
        add(BlockusBlocks.CHERRY_HEDGE, "Cherry Hedge");
        add(BlockusBlocks.PALE_OAK_HEDGE, "Pale Oak Hedge");
        add(BlockusBlocks.WHITE_OAK_HEDGE, "White Oak Hedge");
        add(BlockusBlocks.AZALEA_HEDGE, "Azalea Hedge");
        add(BlockusBlocks.FLOWERING_AZALEA_HEDGE, "Flowering Azalea Hedge");
        add(BlockusBlocks.MOSS_HEDGE, "Moss Hedge");
        add(BlockusBlocks.PALE_MOSS_HEDGE, "Pale Moss Hedge");
        add(BlockusBlocks.WARPED_HEDGE, "Warped Hedge");
        add(BlockusBlocks.CRIMSON_HEDGE, "Crimson Hedge");

        // Patterned Wools
        for (var entry : BlockusBlocks.PATTERNED_WOOL.colorMap().entrySet()) {
            addWoolBundle(entry.getValue(), name(entry.getKey().getName()) + " Patterned Wool");
        }
        for (var entry : BlockusBlocks.GINGHAM_WOOL.colorMap().entrySet()) {
            addWoolBundle(entry.getValue(), name(entry.getKey().getName()) + " Gingham Wool");
        }

        // Neons
        for (var entry : BlockusBlocks.NEON_BLOCK.colorMap().entrySet()) {
            add(entry.getValue(), name(entry.getKey().getName()) + " Neon");
        }
        add(BlockusBlocks.RAINBOW_NEON, "Rainbow Neon");

        // Futurneo Blocks
        for (var entry : BlockusBlocks.FUTURNEO_BLOCK.colorMap().entrySet()) {
            add(entry.getValue(), name(entry.getKey().getName()) + " Futurneo Block");
        }
        add(BlockusBlocks.GRAY_BRIGHT_FUTURNEO_BLOCK, "Gray Bright Futurneo Block");
        add(BlockusBlocks.RAINBOW_FUTURNEO_BLOCK, "Rainbow Futurneo Block");

        // Large flower pot
        add(BlockusBlocks.LARGE_FLOWER_POT, "Large Flower Pot");
        add(BlockusBlocks.POTTED_ROSE_BUSH.block(), "Potted Rose Bush");
        add(BlockusBlocks.POTTED_LILAC.block(), "Potted Lilac");
        add(BlockusBlocks.POTTED_PEONY.block(), "Potted Peony");
        add(BlockusBlocks.POTTED_LARGE_FERN.block(), "Potted Large Fern");
        add(BlockusBlocks.POTTED_OAK.block(), "Potted Oak");
        add(BlockusBlocks.POTTED_SPRUCE.block(), "Potted Spruce");
        add(BlockusBlocks.POTTED_BIRCH.block(), "Potted Birch");
        add(BlockusBlocks.POTTED_JUNGLE.block(), "Potted Jungle");
        add(BlockusBlocks.POTTED_ACACIA.block(), "Potted Acacia");
        add(BlockusBlocks.POTTED_DARK_OAK.block(), "Potted Dark Oak");
        add(BlockusBlocks.POTTED_MANGROVE.block(), "Potted Mangrove");
        add(BlockusBlocks.POTTED_CHERRY_BLOSSOM.block(), "Potted Cherry Blossom");
        add(BlockusBlocks.POTTED_PALE_OAK.block(), "Potted Pale Oak");
        add(BlockusBlocks.POTTED_WHITE_OAK.block(), "Potted White Oak");
        add(BlockusBlocks.POTTED_HUGE_RED_MUSHROOM.block(), "Potted Huge Red Mushroom");
        add(BlockusBlocks.POTTED_HUGE_BROWN_MUSHROOM.block(), "Potted Huge Brown Mushroom");
        add(BlockusBlocks.POTTED_HUGE_CRIMSON_FUNGUS.block(), "Potted Huge Crimson Fungus");
        add(BlockusBlocks.POTTED_HUGE_WARPED_FUNGUS.block(), "Potted Huge Warped Fungus");
        add(BlockusBlocks.POTTED_CACTUS_LARGE.block(), "Large Potted Cactus");
        add(BlockusBlocks.POTTED_BAMBOO_LARGE.block(), "Large Potted Bamboo");
        add(BlockusBlocks.POTTED_AZALEA_LARGE.block(), "Large Potted Azalea");
        add(BlockusBlocks.POTTED_FLOWERING_AZALEA_LARGE.block(), "Large Potted Flowering Azalea");
        add(BlockusBlocks.POTTED_PITCHER_PLANT.block(), "Potted Pitcher Plant");

        // Thatch
        addBssw(BlockusBlocks.THATCH, "Thatch");

        // PLatings
        addBssw(BlockusBlocks.IRON_PLATING, "Iron Plating");
        addBssw(BlockusBlocks.GOLD_PLATING, "Gold Plating");

        // Gates, Chains, Bars
        add(BlockusBlocks.IRON_GATE, "Iron Gate");
        add(BlockusBlocks.GOLDEN_GATE, "Golden Gate");
        add(BlockusBlocks.GOLDEN_CHAIN, "Golden Chain");
        add(BlockusBlocks.GOLDEN_BARS, "Golden Bars");

        // Lanterns
        add(BlockusBlocks.LANTERN_BLOCK, "Lantern Block");
        add(BlockusBlocks.SOUL_LANTERN_BLOCK, "Soul Lantern Block");
        add(BlockusBlocks.SOUL_O_LANTERN, "Soul o'Lantern");
        add(BlockusBlocks.COPPER_JACK_O_LANTERN, "Copper Jack o'Lantern");
        add(BlockusBlocks.AMETHYST_LANTERN, "Amethyst Lantern");
        add(BlockusBlocks.AMETHYST_LANTERN_BLOCK, "Amethyst Lantern Block");
        add(BlockusBlocks.REDSTONE_LANTERN, "Redstone Lantern");
        add(BlockusBlocks.REDSTONE_LANTERN_BLOCK, "Redstone Lantern Block");
        add(BlockusBlocks.REDSTONE_O_LANTERN, "Redstone o'Lantern");

        // Pressure plates & Buttons
        add(BlockusBlocks.POLISHED_ANDESITE_PRESSURE_PLATE, "Polished Andesite Pressure Plate");
        add(BlockusBlocks.POLISHED_ANDESITE_BUTTON, "Polished Andesite Button");
        add(BlockusBlocks.POLISHED_GRANITE_PRESSURE_PLATE, "Polished Granite Pressure Plate");
        add(BlockusBlocks.POLISHED_GRANITE_BUTTON, "Polished Granite Button");
        add(BlockusBlocks.POLISHED_DIORITE_PRESSURE_PLATE, "Polished Diorite Pressure Plate");
        add(BlockusBlocks.POLISHED_DIORITE_BUTTON, "Polished Diorite Button");
        add(BlockusBlocks.LIMESTONE_PRESSURE_PLATE, "Limestone Pressure Plate");
        add(BlockusBlocks.LIMESTONE_BUTTON, "Limestone Button");
        add(BlockusBlocks.MARBLE_PRESSURE_PLATE, "Marble Pressure Plate");
        add(BlockusBlocks.MARBLE_BUTTON, "Marble Button");
        add(BlockusBlocks.BLUESTONE_PRESSURE_PLATE, "Bluestone Pressure Plate");
        add(BlockusBlocks.BLUESTONE_BUTTON, "Bluestone Button");
        add(BlockusBlocks.VIRIDITE_PRESSURE_PLATE, "Viridite Pressure Plate");
        add(BlockusBlocks.VIRIDITE_BUTTON, "Viridite Button");
        add(BlockusBlocks.POLISHED_NETHERRACK_PRESSURE_PLATE, "Polished Netherrack Pressure Plate");
        add(BlockusBlocks.POLISHED_NETHERRACK_BUTTON, "Polished Netherrack Button");
        add(BlockusBlocks.POLISHED_END_STONE_PRESSURE_PLATE, "Polished End Stone Pressure Plate");
        add(BlockusBlocks.POLISHED_END_STONE_BUTTON, "Polished End Stone Button");

        // Snow & Ice
        addBssw(BlockusBlocks.SNOW_BRICKS, "Snow Bricks");
        add(BlockusBlocks.CHISELED_SNOW_BRICKS, "Chiseled Snow Bricks");
        add(BlockusBlocks.SNOW_PILLAR, "Snow Pillar");
        addBssw(BlockusBlocks.PACKED_ICE_BRICKS, "Packed Ice Bricks");
        add(BlockusBlocks.CHISELED_PACKED_ICE, "Chiseled Packed Ice");
        add(BlockusBlocks.PACKED_ICE_PILLAR, "Packed Ice Pillar");

        // Netherite
        add(BlockusBlocks.NETHERITE_STAIRS, "Swaggiest Stairs Ever");
        add(BlockusBlocks.NETHERITE_SLAB, "Swaggiest Slab Ever");

        // Wart Blocks
        add(Blocks.NETHER_WART_BLOCK, "Crimson Wart Block");
        addBssw(BlockusBlocks.CRIMSON_WART_BRICKS, "Crimson Wart Bricks");
        addBssw(BlockusBlocks.WARPED_WART_BRICKS, "Warped Wart Bricks");

        // Amethyst
        addBssw(BlockusBlocks.POLISHED_AMETHYST, "Polished Amethyst");
        addBssw(BlockusBlocks.AMETHYST_BRICKS, "Amethyst Bricks");
        add(BlockusBlocks.CHISELED_AMETHYST, "Chiseled Amethyst");
        add(BlockusBlocks.AMETHYST_PILLAR, "Amethyst Pillar");
        add(BlockusBlocks.AMETHYST_LAMP, "Amethyst Lamp");

        // Dripstone
        addBssw(BlockusBlocks.POLISHED_DRIPSTONE, "Polished Dripstone");
        addBssw(BlockusBlocks.DRIPSTONE_BRICKS, "Dripstone Bricks");
        addBssw(BlockusBlocks.MOSSY_DRIPSTONE_BRICKS, "Mossy Dripstone Bricks");
        add(BlockusBlocks.CRACKED_DRIPSTONE_BRICKS, "Cracked Dripstone Bricks");
        add(BlockusBlocks.CHISELED_DRIPSTONE, "Chiseled Dripstone");
        add(BlockusBlocks.DRIPSTONE_PILLAR, "Dripstone Pillar");

        // Tuff
        addBssw(BlockusBlocks.TUFF_TILES, "Tuff Tiles");
        add(BlockusBlocks.CRACKED_TUFF_BRICKS, "Cracked Tuff Bricks");
        add(BlockusBlocks.CARVED_TUFF_BRICKS, "Carved Tuff Bricks");
        add(BlockusBlocks.TUFF_PILLAR, "Tuff Pillar");
        add(BlockusBlocks.HERRINGBONE_TUFF_BRICKS, "Herringbone Tuff Bricks");
        add(BlockusBlocks.TUFF_CIRCULAR_PAVING, "Tuff Circular Paving");
        add(BlockusBlocks.POLISHED_TUFF_PRESSURE_PLATE, "Polished Tuff Pressure Plate");
        add(BlockusBlocks.POLISHED_TUFF_BUTTON, "Polished Tuff Button");
        addBssw(BlockusBlocks.MOSSY_TUFF_BRICKS, "Mossy Tuff Bricks");

        // Deepslate
        add(BlockusBlocks.DEEPSLATE_PILLAR, "Deepslate Pillar");
        add(BlockusBlocks.HERRINGBONE_DEEPSLATE_BRICKS, "Herringbone Deepslate Bricks");
        add(BlockusBlocks.DEEPSLATE_CIRCULAR_PAVING, "Deepslate Circular Paving");
        add(BlockusBlocks.STURDY_DEEPSLATE, "Sturdy Deepslate");
        add(BlockusBlocks.POLISHED_DEEPSLATE_PRESSURE_PLATE, "Polished Deepslate Pressure Plate");
        add(BlockusBlocks.POLISHED_DEEPSLATE_BUTTON, "Polished Deepslate Button");
        addBssw(BlockusBlocks.MOSSY_DEEPSLATE_BRICKS, "Mossy Deepslate Bricks");
        addBssw(BlockusBlocks.MOSSY_COBBLED_DEEPSLATE, "Mossy Cobbled Deepslate");
        addBssw(BlockusBlocks.COBBLED_DEEPSLATE_BRICKS, "Cobbled Deepslate Bricks");
        addBssw(BlockusBlocks.MOSSY_COBBLED_DEEPSLATE_BRICKS, "Mossy Cobbled Deepslate Bricks");

        // Sculk
        addBssw(BlockusBlocks.POLISHED_SCULK, "Polished Sculk");
        addBssw(BlockusBlocks.SCULK_BRICKS, "Sculk Bricks");
        add(BlockusBlocks.CHISELED_SCULK_BRICKS, "Chiseled Sculk Bricks");
        add(BlockusBlocks.SCULK_PILLAR, "Sculk Pillar");
        add(BlockusBlocks.POLISHED_SCULK_PRESSURE_PLATE, "Polished Sculk Pressure Plate");
        add(BlockusBlocks.POLISHED_SCULK_BUTTON, "Polished Sculk Button");

        // Mud
        add(BlockusBlocks.MUD_BRICK_PILLAR, "Mud Brick Pillar");
        add(BlockusBlocks.CHISELED_MUD_BRICKS, "Chiseled Mud Bricks");

        // Chocolate
        addBssw(BlockusBlocks.CHOCOLATE_BLOCK, "Chocolate Block");
        addBssw(BlockusBlocks.CHOCOLATE_BRICKS, "Chocolate Bricks");
        addBssw(BlockusBlocks.CHOCOLATE_SQUARES, "Chocolate Squares");
        add(BlockusBlocks.CHOCOLATE_TABLET, "Chocolate Tablet");

        // Ore Bricks
        addBssw(BlockusBlocks.IRON_BRICKS, "Iron Bricks");
        addBssw(BlockusBlocks.GOLD_BRICKS, "Gold Bricks");
        addBssw(BlockusBlocks.REDSTONE_BRICKS, "Redstone Bricks");
        addBssw(BlockusBlocks.EMERALD_BRICKS, "Emerald Bricks");
        addBssw(BlockusBlocks.LAPIS_BRICKS, "Lapis Bricks");
        addBssw(BlockusBlocks.DIAMOND_BRICKS, "Diamond Bricks");
        addBssw(BlockusBlocks.NETHERITE_BRICKS, "Netherite Bricks");

        // Copper
        addCopperBlockStairsSlabWall(BlockusBlocks.COPPER_BRICKS, "Copper Bricks");
        addCopperBlockStairsSlabWall(BlockusBlocks.EXPOSED_COPPER_BRICKS, "Exposed Copper Bricks");
        addCopperBlockStairsSlabWall(BlockusBlocks.WEATHERED_COPPER_BRICKS, "Weathered Copper Bricks");
        addCopperBlockStairsSlabWall(BlockusBlocks.OXIDIZED_COPPER_BRICKS, "Oxidized Copper Bricks");
        addCopperBlockStairsSlabWall(BlockusBlocks.COPPER_TUFF_BRICKS, "Copper Tuff Bricks");
        addCopperBlockStairsSlabWall(BlockusBlocks.EXPOSED_COPPER_TUFF_BRICKS, "Exposed Copper Tuff Bricks");
        addCopperBlockStairsSlabWall(BlockusBlocks.WEATHERED_COPPER_TUFF_BRICKS, "Weathered Copper Tuff Bricks");
        addCopperBlockStairsSlabWall(BlockusBlocks.OXIDIZED_COPPER_TUFF_BRICKS, "Oxidized Copper Tuff Bricks");
        addCopper(BlockusBlocks.COPPER_LANTERN_BLOCK, "Copper Lantern Block");
        addCopper(BlockusBlocks.COPPER_GATE, "Copper Gate");

        // Legacy Blocks
        add(BlockusBlocks.LEGACY_BRICKS, "Bricks");
        add(BlockusBlocks.LEGACY_STONECUTTER, "Stonecutter");
        add(BlockusBlocks.LEGACY_GRASS_BLOCK, "Grass Block");
        add(BlockusBlocks.LEGACY_FIRST_GRASS_BLOCK, "Grass Block");
        add(BlockusBlocks.LEGACY_LEAVES, "Leaves");
        add(BlockusBlocks.LEGACY_LOG, "Wood");
        add(BlockusBlocks.LEGACY_SAPLING, "Sapling");
        add(BlockusBlocks.LEGACY_GRAVEL, "Gravel");
        add(BlockusBlocks.LEGACY_COBBLESTONE, "Cobblestone");
        add(BlockusBlocks.LEGACY_FIRST_COBBLESTONE, "Cobblestone");
        add(BlockusBlocks.LEGACY_MOSSY_COBBLESTONE, "Mossy Cobblestone");
        add(BlockusBlocks.LEGACY_IRON_BLOCK, "Block of Iron");
        add(BlockusBlocks.LEGACY_GOLD_BLOCK, "Block of Gold");
        add(BlockusBlocks.LEGACY_EXPLOSION_PROOF_GOLD_BLOCK, "Block of Gold");
        add(BlockusBlocks.LEGACY_DIAMOND_BLOCK, "Block of Diamond");
        add(BlockusBlocks.LEGACY_COAL_BLOCK, "Block of Coal");
        add(BlockusBlocks.LEGACY_LAPIS_BLOCK, "Block of Lapis Lazuli");
        add(BlockusBlocks.LEGACY_SPONGE, "Sponge");
        add(BlockusBlocks.LEGACY_CRYING_OBSIDIAN, "Crying Obsidian");
        add(BlockusBlocks.LEGACY_GLOWING_OBSIDIAN, "Glowing Obsidian");
        add(BlockusBlocks.LEGACY_GLOWSTONE, "Glowstone");
        add(BlockusBlocks.LEGACY_NETHER_REACTOR_CORE, "Nether Reactor Core");
        add(BlockusBlocks.LEGACY_PLANKS, "Planks");
        add(BlockusBlocks.POTTED_LEGACY_TREE.block(), "Potted Legacy Tree");
        add(BlockusBlocks.POTTED_LEGACY_SAPLING, "Potted Legacy Sapling");
        add(BlockusBlocks.LEGACY_ROSE, "Rose");
        add(BlockusBlocks.POTTED_LEGACY_ROSE, "Potted Rose");
        add(BlockusBlocks.LEGACY_BLUE_ROSE, "Rose");
        add(BlockusBlocks.POTTED_LEGACY_BLUE_ROSE, "Potted Rose");

        // Other
        add(BlockusBlocks.PATH, "Path");
        add(BlockusBlocks.SNOW_PATH, "Snow Path");
        add(BlockusBlocks.STARS_BLOCK, "Stars Block");
        add(BlockusBlocks.ENDER_BLOCK, "Ender Block");
        add(BlockusBlocks.CHARCOAL_BLOCK, "Block of Charcoal");
        add(BlockusBlocks.ROTTEN_FLESH_BLOCK, "Block of Rotten Flesh");
        add(BlockusBlocks.SUGAR_BLOCK, "Sugar Block");
        add(BlockusBlocks.LOVE_BLOCK, "Love Block §4<3");
        add(BlockusBlocks.MEMBRANE_BLOCK, "Membrane Block");
        add(BlockusBlocks.REDSTONE_SAND, "Redstone Sand");
        add(BlockusBlocks.NETHER_STAR_BLOCK, "Block of Nether Star");
        add(BlockusBlocks.CHORUS_BLOCK, "Chorus Block");
        add(BlockusBlocks.COOKIE_BLOCK, "Block of Cookie");
        add(BlockusBlocks.WEIGHT_STORAGE_CUBE, "Weight Storage Cube");
        add(BlockusBlocks.COMPANION_CUBE, "Companion Cube");
    }

    public static String editedString(String string) {
        return string.replace("Bricks", "Brick").replace("Tiles", "Tile").replace(" Block", "").replace(" Planks", "");
    }

    // Stairs & slab
    public void addStairsSlab(String string, Block stairs, Block slab) {
        add(stairs, editedString(string) + " Stairs");
        add(slab, editedString(string) + " Slab");
    }

    // Block, stairs & slab
    public void addBlockStairsSlab(String string, Block block, Block stairs, Block slab) {
        add(block, string);
        addStairsSlab(string, stairs, slab);
    }

    // Block, stairs & slab & wall
    public void addBlockStairsSlabWall(String string, Block block, Block stairs, Block slab, Block wall) {
        addBlockStairsSlab(string, block, stairs, slab);
        add(wall, editedString(string) + " Wall");
    }

    // Block, stairs & slab & wall (if exist)
    public void addBssw(BSSWBundle bundle, String string) {
        addBlockStairsSlab(string, bundle.block(), bundle.stairs(), bundle.slab());
        if (bundle.wall() != null) {
            add(bundle.wall(), editedString(string) + " Wall");
        }
    }

    public void addWoodenBss(BSSWBundle bundle, String string) {
        // Stairs & Slab with "Wooden" specified - Used for Mossy Charred Planks
        add(bundle.block(), string);
        add(bundle.stairs(), editedString(string) + " Wooden Stairs");
        add(bundle.slab(), editedString(string) + " Wooden Slab");
    }

    // Wood
    public void addWoodBundle(WoodBundle bundle, String string) {
        String charredException = editedString(string).replace("Charred", "Charred Wooden");
        add(bundle.planks(), string);
        add(bundle.stairs(), charredException + " Stairs");
        add(bundle.slab(), charredException + " Slab");
        add(bundle.fence(), editedString(string) + " Fence");
        add(bundle.fenceGate(), editedString(string) + " Fence Gate");
        add(bundle.door(), charredException + " Door");
        add(bundle.trapdoor(), charredException + " Trapdoor");
        add(bundle.pressurePlate(), charredException + " Pressure Plate");
        add(bundle.button(), charredException + " Button");
        add(bundle.shelf(), editedString(string) + " Shelf");
        add(bundle.sign(), editedString(string) + " Sign");
        add(bundle.sign().getDescriptionId().replace("sign", "wall_sign"), editedString(string) + " Wall Sign");
        add(bundle.hangingSign(), editedString(string) + " Hanging Sign");
        add(bundle.hangingSign().getDescriptionId().replace("hanging_sign", "wall_hanging_sign"), editedString(string) + " Wall Hanging Sign");
    }

    // Boats
    public <T extends Entity> void addBoats(EntityType<T> entity, Item item, String string) {
        add(entity, string);
        add(item, string);
    }

    // Wooden Posts
    public void addWoodenPost(WoodenPostBundle.WoodenPostVariants bundle, String string) {
        add(bundle.block(), string);
        add(bundle.stripped(), "Stripped " + string);
    }

    // Timber Frames, Lattice & Grate
    public void addTimberFrame(TimberFrameBundle.TimberFrameVariants bundle, String wood) {
        add(bundle.block(), wood + " Timber Frame");
        add(bundle.diagonal(), wood + " Diagonal Timber Frame");
        add(bundle.cross(), wood + " Cross Timber Frame");
        add(bundle.lattice(), wood + " Lattice");
        add(bundle.grate(), wood + " Grate");
    }

    // Concrete
    public void addConcrete(ConcreteBundle.ConcreteVariants bundle, String string) {
        String removeBricks = string.replace(" Bricks", "");
        addBlockStairsSlabWall(string, bundle.block(), bundle.stairs(), bundle.slab(), bundle.wall());
        add(bundle.chiseled(), "Chiseled " + removeBricks);
        add(bundle.pillar(), removeBricks + " Pillar");
    }

    // Patterned Wools
    public void addWoolBundle(WoolBundle.WoolVariants bundle, String string) {
        addBlockStairsSlab(string, bundle.block(), bundle.stairs(), bundle.slab());
        add(bundle.carpet(), string.replace("Wool", "Carpet"));
    }

    // Asphalt
    public void addAsphalt(AsphaltBundle.AsphaltVariants bundle, String string) {
        addBlockStairsSlab(string, bundle.block(), bundle.stairs(), bundle.slab());
    }

    // Copper
    public void addCopper(CopperBundle block, String string) {
        add(block.unaffected(), string);
        add(block.exposed(), "Exposed " + string);
        add(block.weathered(), "Weathered " + string);
        add(block.oxidized(), "Oxidized " + string);
        add(block.waxed(), "Waxed " + string);
        add(block.waxedExposed(), "Waxed Exposed " + string);
        add(block.waxedWeathered(), "Waxed Weathered " + string);
        add(block.waxedOxidized(), "Waxed Oxidized " + string);
    }

    public void addCopperBlockStairsSlabWall(CopperBSSWBundle bundle, String string) {
        String waxedString = "Waxed " + string;
        addBlockStairsSlabWall(string, bundle.block(), bundle.stairs(), bundle.slab(), bundle.wall());
        addBlockStairsSlabWall(waxedString, bundle.blockWaxed(), bundle.stairsWaxed(), bundle.slabWaxed(), bundle.wallWaxed());
    }

    private void addTab(ResourceKey<CreativeModeTab> tab, String string) {
        add("itemGroup." + tab.identifier().getPath(), string);
    }

    public static String name(String id) {
        return Arrays.stream(id.split("_"))
            .map(part -> Character.toUpperCase(part.charAt(0)) + part.substring(1))
            .collect(Collectors.joining(" "));
    }
}
