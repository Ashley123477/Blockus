package com.brand.blockus.datagen.providers;

import com.brand.blockus.Blockus;
import com.brand.blockus.registry.content.BlockusBlocks;
import com.brand.blockus.registry.content.bundles.*;
import com.brand.blockus.registry.tag.BlockusBlockTags;
import com.brand.blockus.utils.helper.BlockOrder;
import com.brand.blockus.utils.helper.WoodMaps;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static com.brand.blockus.registry.content.BlockusBlocks.*;

public class BlockusBlockTagProvider extends BlockTagsProvider {

    public BlockusBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture, Blockus.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        this.tag(BlockusBlockTags.AMETHYST_BLOCKS)
            .add(bsswBundle(POLISHED_AMETHYST))
            .add(bsswBundle(AMETHYST_BRICKS))
            .add(CHISELED_AMETHYST)
            .add(AMETHYST_PILLAR)
            .add(AMETHYST_LAMP);

        this.tag(BlockusBlockTags.ANDESITE_BLOCKS)
            .add(bsswBundle(ANDESITE_BRICKS))
            .add(HERRINGBONE_ANDESITE_BRICKS)
            .add(CHISELED_ANDESITE_BRICKS)
            .add(CRACKED_ANDESITE_BRICKS)
            .add(POLISHED_ANDESITE_PILLAR)
            .add(ANDESITE_CIRCULAR_PAVING);

        for (Block block : ASPHALT.all()) {
            tag(BlockusBlockTags.ASPHALT).add(block);
        }
        this.tag(BlockusBlockTags.ASPHALT)
            .add(RAINBOW_ASPHALT);

        this.tag(BlockusBlockTags.BARRIERS)
            .add(CAUTION_BARRIER)
            .add(ROAD_BARRIER);

        this.tag(BlockusBlockTags.BASALT_BLOCKS)
            .add(bsswBundle(ROUGH_BASALT))
            .add(bsswBundle(POLISHED_BASALT_BRICKS))
            .add(CHISELED_POLISHED_BASALT)
            .add(CRACKED_POLISHED_BASALT_BRICKS)
            .add(POLISHED_BASALT_PILLAR)
            .add(HERRINGBONE_POLISHED_BASALT_BRICKS)
            .add(POLISHED_BASALT_CIRCULAR_PAVING);

        this.tag(BlockusBlockTags.BEVELED_GLASS)
            .add(BEVELED_GLASS)
            .add(RAINBOW_BEVELED_GLASS);
        this.tag(BlockusBlockTags.BEVELED_GLASS_PANES)
            .add(BEVELED_GLASS_PANE)
            .add(RAINBOW_BEVELED_GLASS_PANE);
        for (DyeColor color : BlockOrder.COLOR) {
            tag(BlockusBlockTags.BEVELED_GLASS).add(STAINED_BEVELED_GLASS.colorMap().get(color));
            tag(BlockusBlockTags.BEVELED_GLASS_PANES).add(STAINED_BEVELED_GLASS_PANE.colorMap().get(color));
        }

        this.tag(BlockusBlockTags.BLACKSTONE_BLOCKS)
            .add(bsswBundle(POLISHED_BLACKSTONE_TILES))
            .add(POLISHED_BLACKSTONE_PILLAR)
            .add(HERRINGBONE_POLISHED_BLACKSTONE_BRICKS)
            .add(POLISHED_BLACKSTONE_CIRCULAR_PAVING)
            .add(bsswBundle(CRIMSON_WARTY_BLACKSTONE_BRICKS))
            .add(bsswBundle(WARPED_WARTY_BLACKSTONE_BRICKS))
            .add(GOLD_DECORATED_POLISHED_BLACKSTONE)
            .add(BLACKSTONE_DOOR)
            .add(BLACKSTONE_TRAPDOOR)
            .add(STURDY_BLACKSTONE);

        this.tag(BlockusBlockTags.BLAZE_BRICKS)
            .add(bsswBundle(BLAZE_BRICKS))
            .add(BLAZE_PILLAR);

        this.tag(BlockusBlockTags.BLUESTONE)
            .add(bsswBundle(BLUESTONE))
            .add(BLUESTONE_PILLAR)
            .add(bsswBundle(BLUESTONE_BRICKS))
            .add(bsswBundle(BLUESTONE_TILES))
            .add(bsswBundle(POLISHED_BLUESTONE))
            .add(bsswBundle(BLUESTONE_SQUARES))
            .add(bsswBundle(SMALL_BLUESTONE_BRICKS))
            .add(CHISELED_BLUESTONE)
            .add(BLUESTONE_CIRCULAR_PAVING)
            .add(CHISELED_BLUESTONE_PILLAR)
            .add(CHISELED_BLUESTONE_BRICKS)
            .add(BLUESTONE_LINES);

        this.tag(BlockusBlockTags.BRICKS_BLOCKS)
            .add(bsswBundle(LARGE_BRICKS))
            .add(HERRINGBONE_BRICKS)
            .add(bsswBundle(SOAKED_BRICKS))
            .add(HERRINGBONE_SOAKED_BRICKS)
            .add(bsswBundle(SANDY_BRICKS))
            .add(HERRINGBONE_SANDY_BRICKS)
            .add(bsswBundle(CHARRED_BRICKS))
            .add(HERRINGBONE_CHARRED_BRICKS);

        this.tag(BlockusBlockTags.CHOCOLATE_BLOCKS)
            .add(bsswBundle(CHOCOLATE_BLOCK))
            .add(bsswBundle(CHOCOLATE_BRICKS))
            .add(bsswBundle(CHOCOLATE_SQUARES))
            .add(CHOCOLATE_TABLET);

        for (DyeColor color : BlockOrder.COLOR) {
            tag(BlockusBlockTags.COLORED_TILES).add(COLORED_TILES.colorMap().get(color));
        }
        for (ColoredTilesBundle coloredTilesVariants : ColoredTilesBundle.values()) {
            this.tag(BlockusBlockTags.COLORED_TILES).add(coloredTilesVariants.block());
        }
        this.tag(BlockusBlockTags.COLORED_TILES)
            .add(RAINBOW_COLORED_TILES);

        for (ConcreteBundle concreteType : ConcreteBundle.values()) {
            this.tag(BlockusBlockTags.CONCRETE_BLOCKS)
                .addAll(concreteType.all());
        }

        this.tag(BlockusBlockTags.DEEPSLATE_BLOCKS)
            .add(bsswBundle(MOSSY_COBBLED_DEEPSLATE))
            .add(bsswBundle(COBBLED_DEEPSLATE_BRICKS))
            .add(bsswBundle(MOSSY_COBBLED_DEEPSLATE_BRICKS))
            .add(bsswBundle(MOSSY_DEEPSLATE_BRICKS))
            .add(HERRINGBONE_DEEPSLATE_BRICKS)
            .add(DEEPSLATE_PILLAR)
            .add(DEEPSLATE_CIRCULAR_PAVING)
            .add(STURDY_DEEPSLATE);

        this.tag(BlockusBlockTags.DIORITE_BLOCKS)
            .add(bsswBundle(DIORITE_BRICKS))
            .add(HERRINGBONE_DIORITE_BRICKS)
            .add(CHISELED_DIORITE_BRICKS)
            .add(CRACKED_DIORITE_BRICKS)
            .add(POLISHED_DIORITE_PILLAR)
            .add(DIORITE_CIRCULAR_PAVING);

        this.tag(BlockusBlockTags.DRIPSTONE_BLOCKS)
            .add(bsswBundle(POLISHED_DRIPSTONE))
            .add(bsswBundle(DRIPSTONE_BRICKS))
            .add(bsswBundle(MOSSY_DRIPSTONE_BRICKS))
            .add(CRACKED_DRIPSTONE_BRICKS)
            .add(CHISELED_DRIPSTONE)
            .add(DRIPSTONE_PILLAR);

        this.tag(BlockusBlockTags.END_STONE_BLOCKS)
            .add(CHISELED_END_STONE_BRICKS)
            .add(HERRINGBONE_END_STONE_BRICKS)
            .add(bsswBundle(POLISHED_END_STONE))
            .add(CRACKED_END_STONE_BRICKS)
            .add(END_STONE_PILLAR)
            .add(bsswBundle(SMALL_END_STONE_BRICKS))
            .add(PURPUR_DECORATED_END_STONE)
            .add(PHANTOM_PURPUR_DECORATED_END_STONE);

        this.tag(BlockusBlockTags.FOOD_CRATES)
            .add(SWEET_BERRIES_CRATE)
            .add(SALMON_CRATE)
            .add(PUFFERFISH_CRATE)
            .add(TROPICAL_FISH_CRATE)
            .add(COD_CRATE)
            .add(POTATO_CRATE)
            .add(APPLE_CRATE)
            .add(BEETROOT_CRATE)
            .add(CARROT_CRATE)
            .add(BREAD_BOX)
            .add(GOLDEN_APPLE_CRATE)
            .add(GOLDEN_CARROT_CRATE)
            .add(GLOW_BERRIES_CRATE);

        this.tag(BlockusBlockTags.FRAMED_PAPER_BLOCKS)
            .add(FRAMED_PAPER_BLOCK)
            .add(PAPER_WALL)
            .add(PAPER_DOOR)
            .add(PAPER_TRAPDOOR);

        for (DyeColor color : BlockOrder.COLOR) {
            tag(BlockusBlockTags.GLAZED_TERRACOTTA_PILLARS).add(GLAZED_TERRACOTTA_PILLAR.colorMap().get(color));
        }

        this.tag(BlockusBlockTags.GATES)
            .add(GOLDEN_GATE)
            .add(IRON_GATE)
            .addAll(COPPER_GATE.getAll());

        this.tag(BlockusBlockTags.GRANITE_BLOCKS)
            .add(bsswBundle(GRANITE_BRICKS))
            .add(HERRINGBONE_GRANITE_BRICKS)
            .add(CHISELED_GRANITE_BRICKS)
            .add(CRACKED_GRANITE_BRICKS)
            .add(POLISHED_GRANITE_PILLAR)
            .add(GRANITE_CIRCULAR_PAVING);

        this.tag(BlockusBlockTags.HONEYCOMB_BLOCKS).add(bsswBundle(HONEYCOMB_BRICKS));
        this.tag(BlockusBlockTags.ICE_BRICKS)
            .add(bsswBundle(PACKED_ICE_BRICKS))
            .add(CHISELED_PACKED_ICE)
            .add(PACKED_ICE_PILLAR);

        this.tag(BlockusBlockTags.LARGE_FLOWER_POTS).add(LARGE_FLOWER_POT);
        for (PottedLargeBundle pottedLargeType : PottedLargeBundle.values()) {
            this.tag(BlockusBlockTags.LARGE_FLOWER_POTS)
                .add(pottedLargeType.block());
        }

        this.tag(BlockusBlockTags.LANTERN_BLOCKS)
            .add(LANTERN_BLOCK)
            .add(SOUL_LANTERN_BLOCK)
            .add(REDSTONE_LANTERN_BLOCK)
            .add(AMETHYST_LANTERN_BLOCK)
            .addAll(COPPER_LANTERN_BLOCK.getAll());

        this.tag(BlockusBlockTags.LAVA_BRICKS)
            .add(bsswBundle(LAVA_BRICKS))
            .add(CHISELED_LAVA_BRICKS);

        this.tag(BlockusBlockTags.LAVA_POLISHED_BLACKSTONE_BRICKS)
            .add(bsswBundle(LAVA_POLISHED_BLACKSTONE_BRICKS))
            .add(CHISELED_LAVA_POLISHED_BLACKSTONE);

        this.tag(BlockusBlockTags.LIMESTONE)
            .add(bsswBundle(LIMESTONE))
            .add(bsswBundle(POLISHED_LIMESTONE))
            .add(bsswBundle(LIMESTONE_BRICKS))
            .add(bsswBundle(LIMESTONE_TILES))
            .add(LIMESTONE_PILLAR)
            .add(bsswBundle(LIMESTONE_SQUARES))
            .add(bsswBundle(SMALL_LIMESTONE_BRICKS))
            .add(CHISELED_LIMESTONE)
            .add(CHISELED_LIMESTONE_PILLAR)
            .add(CHISELED_LIMESTONE_BRICKS)
            .add(LIMESTONE_LINES)
            .add(LIMESTONE_CIRCULAR_PAVING);

        this.tag(BlockusBlockTags.VIRIDITE)
            .add(bsswBundle(VIRIDITE))
            .add(bsswBundle(POLISHED_VIRIDITE))
            .add(bsswBundle(VIRIDITE_BRICKS))
            .add(bsswBundle(VIRIDITE_TILES))
            .add(VIRIDITE_PILLAR)
            .add(bsswBundle(VIRIDITE_SQUARES))
            .add(bsswBundle(SMALL_VIRIDITE_BRICKS))
            .add(CHISELED_VIRIDITE)
            .add(CHISELED_VIRIDITE_PILLAR)
            .add(CHISELED_VIRIDITE_BRICKS)
            .add(VIRIDITE_CIRCULAR_PAVING)
            .add(VIRIDITE_LINES);

        this.tag(BlockusBlockTags.MAGMA_BRICKS)
            .add(bsswBundle(MAGMA_BRICKS))
            .add(bsswBundle(SMALL_MAGMA_BRICKS))
            .add(CHISELED_MAGMA_BRICKS);

        this.tag(BlockusBlockTags.MARBLE)
            .add(bsswBundle(MARBLE))
            .add(bsswBundle(POLISHED_MARBLE))
            .add(bsswBundle(MARBLE_BRICKS))
            .add(bsswBundle(MARBLE_TILES))
            .add(MARBLE_PILLAR)
            .add(bsswBundle(MARBLE_SQUARES))
            .add(bsswBundle(SMALL_MARBLE_BRICKS))
            .add(CHISELED_MARBLE_PILLAR)
            .add(CHISELED_MARBLE_BRICKS)
            .add(CHISELED_MARBLE)
            .add(MARBLE_LINES)
            .add(MARBLE_CIRCULAR_PAVING);

        for (DyeColor color : BlockOrder.COLOR) {
            tag(BlockusBlockTags.NEON).add(NEON_BLOCK.colorMap().get(color));
        }
        this.tag(BlockusBlockTags.NEON)
            .add(RAINBOW_NEON);

        this.tag(BlockusBlockTags.NETHER_BRICKS)
            .add(bsswBundle(POLISHED_NETHER_BRICKS))
            .add(bsswBundle(POLISHED_RED_NETHER_BRICKS))
            .add(HERRINGBONE_NETHER_BRICKS)
            .add(HERRINGBONE_RED_NETHER_BRICKS)
            .add(NETHER_BRICK_PILLAR)
            .add(RED_NETHER_BRICK_PILLAR)
            .add(bsswBundle(CHARRED_NETHER_BRICKS))
            .add(bsswBundle(POLISHED_CHARRED_NETHER_BRICKS))
            .add(HERRINGBONE_CHARRED_NETHER_BRICKS)
            .add(CHARRED_NETHER_BRICK_PILLAR)
            .add(bsswBundle(TEAL_NETHER_BRICKS))
            .add(bsswBundle(POLISHED_TEAL_NETHER_BRICKS))
            .add(HERRINGBONE_TEAL_NETHER_BRICKS)
            .add(TEAL_NETHER_BRICK_PILLAR);

        this.tag(BlockusBlockTags.NETHERRACK_BLOCKS)
            .add(bsswBundle(POLISHED_NETHERRACK))
            .add(bsswBundle(NETHERRACK_BRICKS))
            .add(NETHERRACK_CIRCULAR_PAVING);

        this.tag(BlockusBlockTags.OBSIDIAN)
            .add(bsswBundle(OBSIDIAN_BRICKS))
            .add(CRACKED_OBSIDIAN_BRICKS)
            .add(bsswBundle(SMALL_OBSIDIAN_BRICKS))
            .add(OBSIDIAN_PILLAR)
            .add(OBSIDIAN_CIRCULAR_PAVING)
            .add(OBSIDIAN_DOOR)
            .add(OBSIDIAN_TRAPDOOR)
            .add(GLOWING_OBSIDIAN)
            .add(LEGACY_GLOWING_OBSIDIAN)
            .addTag(BlockusBlockTags.CRYING_OBSIDIAN);

        this.tag(BlockusBlockTags.CRYING_OBSIDIAN)
            .add(bsswBundle(CRYING_OBSIDIAN_BRICKS))
            .add(CRACKED_CRYING_OBSIDIAN_BRICKS)
            .add(bsswBundle(SMALL_CRYING_OBSIDIAN_BRICKS))
            .add(CRYING_OBSIDIAN_PILLAR)
            .add(CRYING_OBSIDIAN_CIRCULAR_PAVING)
            .add(CRYING_OBSIDIAN_DOOR)
            .add(CRYING_OBSIDIAN_TRAPDOOR)
            .add(LEGACY_CRYING_OBSIDIAN);

        this.tag(BlockusBlockTags.ALL_PATTERNED_WOOLS)
            .addTag(BlockusBlockTags.PATTERNED_WOOL);

        for (WoolBundle woolBundle : WoolBundle.values()) {
            for (var variants : woolBundle.colorMap().values()) {
                this.tag(BlockusBlockTags.PATTERNED_WOOL)
                    .add(variants.block());
                this.tag(BlockusBlockTags.PATTERNED_CARPETS)
                    .add(variants.carpet());
                this.tag(BlockusBlockTags.ALL_PATTERNED_WOOLS)
                    .add(variants.stairs())
                    .add(variants.slab());
            }
        }

        this.tag(BlockusBlockTags.PHANTOM_PURPUR_BLOCKS)
            .add(bsswBundle(PHANTOM_PURPUR_BLOCK))
            .add(PHANTOM_PURPUR_PILLAR)
            .add(bsswBundle(PHANTOM_PURPUR_BRICKS))
            .add(bsswBundle(POLISHED_PHANTOM_PURPUR))
            .add(bsswBundle(PHANTOM_PURPUR_SQUARES))
            .add(bsswBundle(SMALL_PHANTOM_PURPUR_BRICKS))
            .add(CHISELED_PHANTOM_PURPUR)
            .add(PHANTOM_PURPUR_LINES);

        this.tag(BlockusBlockTags.PLATINGS)
            .add(bsswBundle(IRON_PLATING))
            .add(bsswBundle(GOLD_PLATING));

        this.tag(BlockusBlockTags.PRISMARINE_BLOCKS)
            .add(PRISMARINE_CIRCULAR_PAVING)
            .add(CHISELED_DARK_PRISMARINE)
            .add(DARK_PRISMARINE_PILLAR)
            .add(CHISELED_PRISMARINE)
            .add(PRISMARINE_PILLAR)
            .add(bsswBundle(PRISMARINE_TILES));

        this.tag(BlockusBlockTags.PURPUR_BLOCKS)
            .add(bsswBundle(PURPUR_BRICKS))
            .add(bsswBundle(POLISHED_PURPUR))
            .add(bsswBundle(PURPUR_SQUARES))
            .add(bsswBundle(SMALL_PURPUR_BRICKS))
            .add(CHISELED_PURPUR)
            .add(PURPUR_LINES)
            .addTag(BlockusBlockTags.PHANTOM_PURPUR_BLOCKS);

        this.tag(BlockusBlockTags.QUARTZ_BLOCKS)
            .add(bsswBundle(QUARTZ_TILES))
            .add(QUARTZ_CIRCULAR_PAVING);

        this.tag(BlockusBlockTags.RAINBOW_BLOCKS)
            .add(RAINBOW_BLOCK)
            .add(bsswBundle(RAINBOW_BRICKS));

        this.tag(BlockusBlockTags.RED_SANDSTONE)
            .add(bsswBundle(ROUGH_RED_SANDSTONE))
            .add(bsswBundle(RED_SANDSTONE_BRICKS))
            .add(bsswBundle(SMALL_RED_SANDSTONE_BRICKS))
            .add(GOLD_DECORATED_RED_SANDSTONE)
            .add(LAPIS_DECORATED_RED_SANDSTONE)
            .add(RED_SANDSTONE_PILLAR);

        this.tag(BlockusBlockTags.RESIN_BLOCKS)
            .add(bsswBundle(LARGE_RESIN_BRICKS))
            .add(HERRINGBONE_RESIN_BRICKS)
            .add(RESIN_BRICK_PILLAR);

        this.tag(BlockusBlockTags.SANDSTONE)
            .add(bsswBundle(ROUGH_SANDSTONE))
            .add(bsswBundle(SANDSTONE_BRICKS))
            .add(bsswBundle(SMALL_SANDSTONE_BRICKS))
            .add(GOLD_DECORATED_SANDSTONE)
            .add(LAPIS_DECORATED_SANDSTONE)
            .add(SANDSTONE_PILLAR);

        this.tag(BlockusBlockTags.SCULK_BLOCKS)
            .add(bsswBundle(POLISHED_SCULK))
            .add(bsswBundle(SCULK_BRICKS))
            .add(CHISELED_SCULK_BRICKS)
            .add(SCULK_PILLAR);

        this.tag(BlockusBlockTags.SHINGLES)
            .add(bsswBundle(SHINGLES));

        for (DyeColor color : BlockOrder.COLOR) {
            for (Block block : STAINED_SHINGLES.colorMap().get(color).all()) {
                tag(BlockusBlockTags.SHINGLES).add(block);
            }
        }

        for (Block block : WOODEN_POST.all()) {
            tag(BlockusBlockTags.WOODEN_POSTS).add(block);
        }

        this.tag(BlockusBlockTags.HEDGES)
            .add(OAK_HEDGE)
            .add(SPRUCE_HEDGE)
            .add(BIRCH_HEDGE)
            .add(JUNGLE_HEDGE)
            .add(ACACIA_HEDGE)
            .add(DARK_OAK_HEDGE)
            .add(MANGROVE_HEDGE)
            .add(CHERRY_HEDGE)
            .add(PALE_OAK_HEDGE)
            .add(WHITE_OAK_HEDGE)
            .add(CRIMSON_HEDGE)
            .add(WARPED_HEDGE)
            .add(AZALEA_HEDGE)
            .add(FLOWERING_AZALEA_HEDGE)
            .add(MOSS_HEDGE)
            .add(PALE_MOSS_HEDGE);

        this.tag(BlockusBlockTags.SNOW_BRICKS)
            .add(bsswBundle(SNOW_BRICKS))
            .add(CHISELED_SNOW_BRICKS)
            .add(SNOW_PILLAR);

        this.tag(BlockusBlockTags.SOUL_SANDSTONE)
            .add(bsswBundle(SOUL_SANDSTONE))
            .add(bsswBundle(ROUGH_SOUL_SANDSTONE))
            .add(bsswBundle(SMOOTH_SOUL_SANDSTONE))
            .add(bsswBundle(SOUL_SANDSTONE_BRICKS))
            .add(bsswBundle(SMALL_SOUL_SANDSTONE_BRICKS))
            .add(CUT_SOUL_SANDSTONE)
            .add(CUT_SOUL_SANDSTONE_SLAB)
            .add(CHISELED_SOUL_SANDSTONE)
            .add(GOLD_DECORATED_SOUL_SANDSTONE)
            .add(LAPIS_DECORATED_SOUL_SANDSTONE)
            .add(SOUL_SANDSTONE_PILLAR);

        this.tag(BlockusBlockTags.SOUL_SOILS)
            .add(Blocks.SOUL_SAND)
            .add(Blocks.SOUL_SOIL);

        for (DyeColor color : BlockOrder.COLOR) {
            for (Block block : STAINED_STONE_BRICKS.colorMap().get(color).all()) {
                tag(BlockusBlockTags.STAINED_STONE_BRICKS).add(block);
            }
        }

        this.tag(BlockusBlockTags.STONE_BLOCKS)
            .add(bsswBundle(COBBLESTONE_BRICKS))
            .add(bsswBundle(MOSSY_COBBLESTONE_BRICKS))
            .add(CHISELED_STONE)
            .add(bsswBundle(STONE_TILES))
            .add(STONE_BRICK_PILLAR)
            .add(HERRINGBONE_STONE_BRICKS)
            .add(STONE_CIRCULAR_PAVING)
            .add(SMOOTH_STONE_STAIRS)
            .add(STONE_DOOR)
            .add(STONE_TRAPDOOR)
            .add(STURDY_STONE);

        this.tag(BlockusBlockTags.THATCH).add(bsswBundle(THATCH));

        for (var wood : WoodMaps.values()) {
            var variants = TIMBER_FRAME.woodMap().get(wood);
            this.tag(BlockusBlockTags.TIMBER_FRAMES).add(variants.block()).add(variants.diagonal()).add(variants.cross());
            this.tag(BlockusBlockTags.WOODEN_LATTICES).add(variants.lattice());
            this.tag(BlockusBlockTags.WOODEN_GRATES).add(variants.grate());
        }

        this.tag(BlockusBlockTags.TUFF_BLOCKS)
            .add(bsswBundle(MOSSY_TUFF_BRICKS))
            .add(bsswBundle(TUFF_TILES))
            .add(CRACKED_TUFF_BRICKS)
            .add(CARVED_TUFF_BRICKS)
            .add(HERRINGBONE_TUFF_BRICKS)
            .add(TUFF_PILLAR)
            .add(TUFF_CIRCULAR_PAVING);

        this.tag(BlockusBlockTags.WARPED_NETHER_GRASS)
            .add(Blocks.NETHER_SPROUTS)
            .add(Blocks.WARPED_ROOTS);

        this.tag(BlockusBlockTags.WATER_BRICKS)
            .add(bsswBundle(WATER_BRICKS))
            .add(CHISELED_WATER_BRICKS);

        this.tag(BlockusBlockTags.WHITE_OAK_LOGS)
            .add(WHITE_OAK_LOG)
            .add(WHITE_OAK_WOOD)
            .add(STRIPPED_WHITE_OAK_LOG)
            .add(STRIPPED_WHITE_OAK_WOOD)
            .add(SMALL_LOGS.get(WoodMaps.WHITE_OAK.getId()));

        WOODEN_MOSAIC.forEach(block -> this.tag(BlockusBlockTags.ALL_WOODEN_MOSAICS).add(block.all()));
        MOSSY_PLANKS.forEach(block -> this.tag(BlockusBlockTags.ALL_MOSSY_PLANKS).add(block.all()));

        this.tag(BlockusBlockTags.ALL_WOODEN_MOSAICS)
            .add(Blocks.BAMBOO_MOSAIC)
            .add(Blocks.BAMBOO_MOSAIC_STAIRS)
            .add(Blocks.BAMBOO_MOSAIC_SLAB);

        for (CopperBSSWBundle bundle : CopperBSSWBundle.values()) {
            for (Block block : bundle.all()) {
                if (block.toString().contains("tuff")) {
                    this.tag(BlockusBlockTags.TUFF_BLOCKS)
                        .add(block);
                } else {
                    this.tag(BlockusBlockTags.COPPER_BLOCKS)
                        .add(block);
                }
            }
        }

        this.tag(BlockusBlockTags.NETHER_PORTAL_FRAME_BLOCKS)
            .add(Blocks.OBSIDIAN)
            .add(OBSIDIAN_BRICKS.block())
            .add(CRACKED_OBSIDIAN_BRICKS)
            .add(SMALL_OBSIDIAN_BRICKS.block())
            .add(OBSIDIAN_PILLAR)
            .add(OBSIDIAN_CIRCULAR_PAVING)
            .add(GLOWING_OBSIDIAN)
            .add(LEGACY_GLOWING_OBSIDIAN);

        // Conventional Block Tags
        this.tag(Tags.Blocks.GLASS_BLOCKS).addTag(BlockusBlockTags.BEVELED_GLASS);
        this.tag(Tags.Blocks.GLASS_BLOCKS_COLORLESS).add(BEVELED_GLASS);
        this.tag(Tags.Blocks.GLASS_PANES).addTag(BlockusBlockTags.BEVELED_GLASS_PANES);
        this.tag(Tags.Blocks.GLASS_PANES_COLORLESS).add(BEVELED_GLASS_PANE);
        this.tag(Tags.Blocks.FLOWERS_SMALL).add(RAINBOW_ROSE);

        // Mining Block Tags
        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
            .add(NETHERITE_STAIRS)
            .add(NETHERITE_SLAB)
            .add(CHARCOAL_BLOCK)
            .add(ENDER_BLOCK)
            .add(NETHER_STAR_BLOCK)
            .add(LOVE_BLOCK)
            .add(WEIGHT_STORAGE_CUBE)
            .add(COMPANION_CUBE)
            .add(CAUTION_BLOCK)
            .add(STARS_BLOCK)
            .add(LEGACY_BRICKS)
            .add(LEGACY_FIRST_COBBLESTONE)
            .add(LEGACY_COBBLESTONE)
            .add(LEGACY_MOSSY_COBBLESTONE)
            .add(LEGACY_IRON_BLOCK)
            .add(LEGACY_GOLD_BLOCK)
            .add(LEGACY_COAL_BLOCK)
            .add(LEGACY_EXPLOSION_PROOF_GOLD_BLOCK)
            .add(LEGACY_DIAMOND_BLOCK)
            .add(LEGACY_LAPIS_BLOCK)
            .add(LEGACY_STONECUTTER)
            .add(LEGACY_NETHER_REACTOR_CORE)
            .add(bsswBundle(CRIMSON_WART_BRICKS))
            .add(bsswBundle(WARPED_WART_BRICKS))
            .add(bsswBundle(NETHER_TILES))
            .add(bsswBundle(END_TILES))
            .add(CHISELED_MUD_BRICKS)
            .add(MUD_BRICK_PILLAR)
            .add(bsswBundle(IRON_BRICKS))
            .add(bsswBundle(GOLD_BRICKS))
            .add(bsswBundle(LAPIS_BRICKS))
            .add(bsswBundle(REDSTONE_BRICKS))
            .add(bsswBundle(EMERALD_BRICKS))
            .add(bsswBundle(DIAMOND_BRICKS))
            .add(bsswBundle(NETHERITE_BRICKS))
            .add(FROZEN_MAGMA_BLOCK)
            .addTag(BlockusBlockTags.AMETHYST_BLOCKS)
            .addTag(BlockusBlockTags.OBSIDIAN)
            .addTag(BlockusBlockTags.STAINED_STONE_BRICKS)
            .addTag(BlockusBlockTags.MARBLE)
            .addTag(BlockusBlockTags.LIMESTONE)
            .addTag(BlockusBlockTags.BLUESTONE)
            .addTag(BlockusBlockTags.VIRIDITE)
            .addTag(BlockusBlockTags.PURPUR_BLOCKS)
            .addTag(BlockusBlockTags.QUARTZ_BLOCKS)
            .addTag(BlockusBlockTags.SANDSTONE)
            .addTag(BlockusBlockTags.RED_SANDSTONE)
            .addTag(BlockusBlockTags.SOUL_SANDSTONE)
            .addTag(BlockusBlockTags.STONE_BLOCKS)
            .addTag(BlockusBlockTags.ANDESITE_BLOCKS)
            .addTag(BlockusBlockTags.DIORITE_BLOCKS)
            .addTag(BlockusBlockTags.GRANITE_BLOCKS)
            .addTag(BlockusBlockTags.BLACKSTONE_BLOCKS)
            .addTag(BlockusBlockTags.BASALT_BLOCKS)
            .addTag(BlockusBlockTags.LAVA_BRICKS)
            .addTag(BlockusBlockTags.LAVA_POLISHED_BLACKSTONE_BRICKS)
            .addTag(BlockusBlockTags.WATER_BRICKS)
            .addTag(BlockusBlockTags.ICE_BRICKS)
            .addTag(BlockusBlockTags.MAGMA_BRICKS)
            .addTag(BlockusBlockTags.BLAZE_BRICKS)
            .addTag(BlockusBlockTags.NETHERRACK_BLOCKS)
            .addTag(BlockusBlockTags.NETHER_BRICKS)
            .addTag(BlockusBlockTags.PRISMARINE_BLOCKS)
            .addTag(BlockusBlockTags.BRICKS_BLOCKS)
            .addTag(BlockusBlockTags.HONEYCOMB_BLOCKS)
            .addTag(BlockusBlockTags.END_STONE_BLOCKS)
            .addTag(BlockusBlockTags.RAINBOW_BLOCKS)
            .addTag(BlockusBlockTags.CONCRETE_BLOCKS)
            .addTag(BlockusBlockTags.DEEPSLATE_BLOCKS)
            .addTag(BlockusBlockTags.SCULK_BLOCKS)
            .addTag(BlockusBlockTags.TUFF_BLOCKS)
            .addTag(BlockusBlockTags.DRIPSTONE_BLOCKS)
            .addTag(BlockusBlockTags.CHOCOLATE_BLOCKS)
            .addTag(BlockusBlockTags.ASPHALT)
            .addTag(BlockusBlockTags.SHINGLES)
            .addTag(BlockusBlockTags.COLORED_TILES)
            .addTag(BlockusBlockTags.GLAZED_TERRACOTTA_PILLARS)
            .addTag(BlockusBlockTags.PLATINGS)
            .addTag(BlockusBlockTags.LARGE_FLOWER_POTS)
            .addTag(BlockusBlockTags.COPPER_BLOCKS)
            .addTag(BlockusBlockTags.RESIN_BLOCKS)
            .addTag(BlockusBlockTags.LANTERN_BLOCKS)
            .addTag(BlockusBlockTags.GATES)
            .addTag(BlockTags.STONE_PRESSURE_PLATES)
            .add(OBSIDIAN_PRESSURE_PLATE);

        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
            .remove(SNOW_BRICKS.wall());

        this.tag(BlockTags.MINEABLE_WITH_AXE)
            .add(LEGACY_PLANKS)
            .add(SOUL_O_LANTERN)
            .add(COPPER_JACK_O_LANTERN)
            .add(REDSTONE_O_LANTERN)
            .add(WOODEN_FRAME)
            .addTag(BlockusBlockTags.FRAMED_PAPER_BLOCKS)
            .addTag(BlockusBlockTags.TIMBER_FRAMES)
            .addTag(BlockusBlockTags.WOODEN_LATTICES)
            .addTag(BlockusBlockTags.WOODEN_GRATES)
            .addTag(BlockusBlockTags.FOOD_CRATES)
            .addTag(BlockusBlockTags.ALL_WOODEN_MOSAICS)
            .addTag(BlockusBlockTags.ALL_MOSSY_PLANKS)
            .addTag(BlockusBlockTags.WOODEN_POSTS);

        this.tag(BlockTags.MINEABLE_WITH_HOE)
            .add(ROTTEN_FLESH_BLOCK)
            .add(CHORUS_BLOCK)
            .add(LEGACY_SPONGE)
            .add(WHITE_OAK_LEAVES)
            .add(LEGACY_LEAVES)
            .addTag(BlockusBlockTags.THATCH)
            .addTag(BlockusBlockTags.HEDGES);

        this.tag(BlockTags.MINEABLE_WITH_SHOVEL)
            .add(PATH)
            .add(SNOW_PATH)
            .add(SUGAR_BLOCK)
            .add(REDSTONE_SAND)
            .add(LEGACY_FIRST_GRASS_BLOCK)
            .add(LEGACY_GRASS_BLOCK)
            .add(LEGACY_GRAVEL)
            .addTag(BlockusBlockTags.SNOW_BRICKS);

        this.tag(BlockTags.SWORD_EFFICIENT)
            .add(SOUL_O_LANTERN)
            .add(COPPER_JACK_O_LANTERN)
            .add(REDSTONE_O_LANTERN)
            .add(CHORUS_BLOCK);

        this.tag(BlockTags.NEEDS_DIAMOND_TOOL)
            .addTag(BlockusBlockTags.OBSIDIAN)
            .add(NETHERITE_STAIRS)
            .add(NETHERITE_SLAB)
            .add(bsswBundle(NETHERITE_BRICKS));

        this.tag(BlockTags.NEEDS_IRON_TOOL)
            .add(bsswBundle(GOLD_BRICKS))
            .add(bsswBundle(DIAMOND_BRICKS))
            .add(bsswBundle(EMERALD_BRICKS))
            .add(NETHER_STAR_BLOCK);

        this.tag(BlockTags.NEEDS_STONE_TOOL)
            .add(ENDER_BLOCK)
            .add(bsswBundle(IRON_BRICKS))
            .add(bsswBundle(LAPIS_BRICKS));

        // Vanilla Block Tags
        this.tag(BlockTags.OAK_LOGS).add(SMALL_LOGS.get(WoodMaps.OAK.getId()));
        this.tag(BlockTags.SPRUCE_LOGS).add(SMALL_LOGS.get(WoodMaps.SPRUCE.getId()));
        this.tag(BlockTags.BIRCH_LOGS).add(SMALL_LOGS.get(WoodMaps.BIRCH.getId()));
        this.tag(BlockTags.JUNGLE_LOGS).add(SMALL_LOGS.get(WoodMaps.JUNGLE.getId()));
        this.tag(BlockTags.ACACIA_LOGS).add(SMALL_LOGS.get(WoodMaps.ACACIA.getId()));
        this.tag(BlockTags.DARK_OAK_LOGS).add(SMALL_LOGS.get(WoodMaps.DARK_OAK.getId()));
        this.tag(BlockTags.MANGROVE_LOGS).add(SMALL_LOGS.get(WoodMaps.MANGROVE.getId()));
        this.tag(BlockTags.CHERRY_LOGS).add(SMALL_LOGS.get(WoodMaps.CHERRY.getId()));
        this.tag(BlockTags.PALE_OAK_LOGS).add(SMALL_LOGS.get(WoodMaps.PALE_OAK.getId()));
        this.tag(BlockTags.CRIMSON_STEMS).add(SMALL_LOGS.get(WoodMaps.CRIMSON.getId()));
        this.tag(BlockTags.WARPED_STEMS).add(SMALL_LOGS.get(WoodMaps.WARPED.getId()));
        this.tag(BlockTags.LOGS_THAT_BURN)
            .addTag(BlockusBlockTags.WHITE_OAK_LOGS)
            .add(LEGACY_LOG);
        this.tag(BlockTags.OVERWORLD_NATURAL_LOGS).add(WHITE_OAK_LOG);
        this.tag(BlockTags.LEAVES)
            .add(WHITE_OAK_LEAVES)
            .add(LEGACY_LEAVES);


        for (WoodBundle woodBundle : WoodBundle.values()) {
            this.tag(BlockTags.PLANKS).add(woodBundle.planks());
            this.tag(BlockTags.WOODEN_STAIRS).add(woodBundle.stairs());
            this.tag(BlockTags.WOODEN_SLABS).add(woodBundle.slab());
            this.tag(BlockTags.WOODEN_FENCES).add(woodBundle.fence());
            this.tag(BlockTags.FENCE_GATES).add(woodBundle.fenceGate());
            this.tag(BlockTags.WOODEN_DOORS).add(woodBundle.door());
            this.tag(BlockTags.WOODEN_TRAPDOORS).add(woodBundle.trapdoor());
            this.tag(BlockTags.WOODEN_PRESSURE_PLATES).add(woodBundle.pressurePlate());
            this.tag(BlockTags.WOODEN_BUTTONS).add(woodBundle.button());
            this.tag(BlockTags.WOODEN_SHELVES).add(woodBundle.shelf());
            this.tag(BlockTags.STANDING_SIGNS).add(woodBundle.standingSign());
            this.tag(BlockTags.WALL_SIGNS).add(woodBundle.wallSign());
            this.tag(BlockTags.CEILING_HANGING_SIGNS).add(woodBundle.ceilingHangingSign());
            this.tag(BlockTags.WALL_HANGING_SIGNS).add(woodBundle.wallHangingSign());
        }

        this.tag(BlockTags.PLANKS).add(LEGACY_PLANKS);
        HERRINGBONE_PLANKS.forEach(block -> this.tag(BlockTags.PLANKS).add(block));

        for (BSSWBundle bundle : BSSWBundle.values()) {
            this.tag(BlockTags.STAIRS).add(bundle.stairs());
            this.tag(BlockTags.SLABS).add(bundle.slab());
            if (bundle.wall() != null) {
                this.tag(BlockTags.WALLS).add(bundle.wall());
            }
        }

        for (ConcreteBundle bundle : ConcreteBundle.values()) {
            for (var variants : bundle.colorMap().values()) {
                this.tag(BlockTags.STAIRS).add(variants.stairs());
                this.tag(BlockTags.SLABS).add(variants.slab());
                this.tag(BlockTags.WALLS).add(variants.wall());
            }
        }

        for (AsphaltBundle.AsphaltVariants variants : BlockusBlocks.ASPHALT.colorMap().values()) {
            this.tag(BlockTags.STAIRS).add(variants.stairs());
            this.tag(BlockTags.SLABS).add(variants.slab());
        }

        for (CopperBSSWBundle bundle : CopperBSSWBundle.values()) {
            this.tag(BlockTags.STAIRS).addAll(bundle.allStairs());
            this.tag(BlockTags.SLABS).addAll(bundle.allSlabs());
            this.tag(BlockTags.WALLS).addAll(bundle.allWalls());
        }

        this.tag(BlockTags.STAIRS)
            .add(NETHERITE_STAIRS)
            .add(SMOOTH_STONE_STAIRS);

        this.tag(BlockTags.SLABS)
            .add(CUT_SOUL_SANDSTONE_SLAB)
            .add(NETHERITE_SLAB);

        this.tag(BlockTags.WALLS)
            .addTag(BlockusBlockTags.BARRIERS);

        this.tag(BlockTags.PRESSURE_PLATES).add(OBSIDIAN_PRESSURE_PLATE);
        this.tag(BlockTags.STONE_PRESSURE_PLATES)
            .add(POLISHED_ANDESITE_PRESSURE_PLATE)
            .add(POLISHED_DIORITE_PRESSURE_PLATE)
            .add(POLISHED_GRANITE_PRESSURE_PLATE)
            .add(LIMESTONE_PRESSURE_PLATE)
            .add(MARBLE_PRESSURE_PLATE)
            .add(BLUESTONE_PRESSURE_PLATE)
            .add(VIRIDITE_PRESSURE_PLATE)
            .add(POLISHED_NETHERRACK_PRESSURE_PLATE)
            .add(POLISHED_END_STONE_PRESSURE_PLATE)
            .add(POLISHED_BASALT_PRESSURE_PLATE)
            .add(POLISHED_DEEPSLATE_PRESSURE_PLATE)
            .add(POLISHED_TUFF_PRESSURE_PLATE)
            .add(POLISHED_SCULK_PRESSURE_PLATE);

        this.tag(BlockTags.STONE_BUTTONS)
            .add(POLISHED_ANDESITE_BUTTON)
            .add(POLISHED_DIORITE_BUTTON)
            .add(POLISHED_GRANITE_BUTTON)
            .add(LIMESTONE_BUTTON)
            .add(MARBLE_BUTTON)
            .add(BLUESTONE_BUTTON)
            .add(VIRIDITE_BUTTON)
            .add(POLISHED_NETHERRACK_BUTTON)
            .add(POLISHED_END_STONE_BUTTON)
            .add(POLISHED_BASALT_BUTTON)
            .add(POLISHED_DEEPSLATE_BUTTON)
            .add(POLISHED_TUFF_BUTTON)
            .add(POLISHED_SCULK_BUTTON);

        this.tag(BlockTags.DOORS)
            .add(OBSIDIAN_DOOR)
            .add(CRYING_OBSIDIAN_DOOR)
            .add(STONE_DOOR)
            .add(BLACKSTONE_DOOR)
            .addTag(BlockusBlockTags.GATES);
        this.tag(BlockTags.WOODEN_DOORS).add(PAPER_DOOR);


        this.tag(BlockTags.TRAPDOORS)
            .add(OBSIDIAN_TRAPDOOR)
            .add(CRYING_OBSIDIAN_TRAPDOOR)
            .add(STONE_TRAPDOOR)
            .add(BLACKSTONE_TRAPDOOR);
        this.tag(BlockTags.WOODEN_TRAPDOORS).add(PAPER_TRAPDOOR);

        this.tag(BlockTags.SAPLINGS).add(WHITE_OAK_SAPLING);
        this.tag(BlockTags.FLOWERS).add(FLOWERING_AZALEA_HEDGE);
        this.tag(BlockTags.SMALL_FLOWERS)
            .add(RAINBOW_ROSE)
            .add(LEGACY_ROSE)
            .add(LEGACY_BLUE_ROSE);

        this.tag(BlockTags.DIRT)
            .add(LEGACY_GRASS_BLOCK)
            .add(LEGACY_FIRST_GRASS_BLOCK);

        this.tag(BlockTags.WOOL).addTag(BlockusBlockTags.ALL_PATTERNED_WOOLS);
        this.tag(BlockTags.WOOL_CARPETS).addTag(BlockusBlockTags.PATTERNED_CARPETS);
        this.tag(BlockTags.TERRACOTTA).addTag(BlockusBlockTags.SHINGLES);
        this.tag(BlockTags.BARS).add(GOLDEN_BARS);
        this.tag(BlockTags.CHAINS).add(GOLDEN_CHAIN);
        this.tag(BlockTags.LANTERNS)
            .add(REDSTONE_LANTERN)
            .add(AMETHYST_LANTERN);

        this.tag(BlockTags.STONE_ORE_REPLACEABLES)
            .add(LIMESTONE.block())
            .add(MARBLE.block());

        this.tag(BlockTags.DEEPSLATE_ORE_REPLACEABLES)
            .add(BLUESTONE.block())
            .add(VIRIDITE.block());

        this.tag(BlockTags.BASE_STONE_OVERWORLD)
            .add(LIMESTONE.block())
            .add(MARBLE.block())
            .add(BLUESTONE.block())
            .add(VIRIDITE.block());

        this.tag(BlockTags.IMPERMEABLE)
            .addTag(BlockusBlockTags.BEVELED_GLASS)
            .addTag(BlockusBlockTags.NEON);

        this.tag(BlockTags.DRAGON_IMMUNE)
            .addTag(BlockusBlockTags.OBSIDIAN)
            .add(NETHER_STAR_BLOCK);

        this.tag(BlockTags.INFINIBURN_OVERWORLD)
            .addTag(BlockusBlockTags.NETHERRACK_BLOCKS)
            .addTag(BlockusBlockTags.MAGMA_BRICKS)
            .add(CHARCOAL_BLOCK);

        this.tag(BlockTags.VIBRATION_RESONATORS).addTag(BlockusBlockTags.AMETHYST_BLOCKS);
        this.tag(BlockTags.CRYSTAL_SOUND_BLOCKS).addTag(BlockusBlockTags.AMETHYST_BLOCKS);

        this.tag(BlockTags.SOUL_FIRE_BASE_BLOCKS)
            .addTag(BlockusBlockTags.SOUL_SANDSTONE)
            .addTag(BlockusBlockTags.PHANTOM_PURPUR_BLOCKS);

        this.tag(BlockTags.SOUL_SPEED_BLOCKS)
            .addTag(BlockusBlockTags.SOUL_SANDSTONE)
            .add(SOUL_SANDSTONE.wall())
            .add(SOUL_SANDSTONE_BRICKS.wall())
            .add(SMALL_SOUL_SANDSTONE_BRICKS.wall());

        this.tag(BlockTags.FLOWER_POTS)
            .add(POTTED_WHITE_OAK_SAPLING)
            .add(POTTED_RAINBOW_ROSE)
            .add(POTTED_LEGACY_ROSE)
            .add(POTTED_LEGACY_BLUE_ROSE);

        this.tag(BlockTags.ICE)
            .add(PACKED_ICE_BRICKS.block())
            .add(CHISELED_PACKED_ICE)
            .add(PACKED_ICE_PILLAR);

        this.tag(BlockTags.BEACON_BASE_BLOCKS)
            .add(LEGACY_GOLD_BLOCK)
            .add(LEGACY_EXPLOSION_PROOF_GOLD_BLOCK)
            .add(LEGACY_IRON_BLOCK)
            .add(LEGACY_DIAMOND_BLOCK)
            .add(NETHERITE_SLAB)
            .add(NETHERITE_STAIRS)
            .add(NETHER_STAR_BLOCK)
            .addAll(bssBundle(IRON_BRICKS))
            .addAll(bssBundle(GOLD_BRICKS))
            .addAll(bssBundle(EMERALD_BRICKS))
            .addAll(bssBundle(DIAMOND_BRICKS))
            .addAll(bssBundle(NETHERITE_BRICKS));

        this.tag(BlockTags.ANIMALS_SPAWNABLE_ON)
            .add(LEGACY_GRASS_BLOCK)
            .add(LEGACY_FIRST_GRASS_BLOCK);

        this.tag(BlockTags.BEE_ATTRACTIVE)
            .add(RAINBOW_ROSE)
            .add(LEGACY_ROSE)
            .add(LEGACY_BLUE_ROSE)
            .add(FLOWERING_AZALEA_HEDGE);

        this.tag(BlockTags.INSIDE_STEP_SOUND_BLOCKS).add(RAINBOW_PETALS);
        this.tag(BlockTags.GUARDED_BY_PIGLINS)
            .add(LEGACY_GOLD_BLOCK)
            .add(LEGACY_EXPLOSION_PROOF_GOLD_BLOCK)
            .add(GOLDEN_CHAIN)
            .add(GOLDEN_BARS)
            .add(GOLDEN_GATE)
            .add(GOLD_DECORATED_SANDSTONE)
            .add(GOLD_DECORATED_RED_SANDSTONE)
            .add(GOLD_DECORATED_SOUL_SANDSTONE)
            .add(GOLD_DECORATED_POLISHED_BLACKSTONE)
            .add(bsswBundle(GOLD_PLATING))
            .add(bsswBundle(GOLD_BRICKS))
            .add(GOLDEN_APPLE_CRATE)
            .add(GOLDEN_CARROT_CRATE);

        this.tag(BlockTags.PIGLIN_REPELLENTS)
            .add(SOUL_LANTERN_BLOCK)
            .add(SOUL_O_LANTERN);

        this.tag(BlockTags.CANNOT_SUPPORT_SEAGRASS).add(FROZEN_MAGMA_BLOCK);
        this.tag(BlockTags.CANNOT_SUPPORT_KELP).add(FROZEN_MAGMA_BLOCK);
        this.tag(BlockTags.HAPPY_GHAST_AVOIDS).add(FROZEN_MAGMA_BLOCK);
    }

    public static Block[] bsswBundle(BSSWBundle block) {
        return block.all();
    }

    public static List<Block> bssBundle(BSSWBundle block) {
        return block.noWall();
    }

}
