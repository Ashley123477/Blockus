package com.brand.blockus;

import com.brand.blockus.registry.content.bundles.*;
import com.brand.blockus.utils.helper.WoodMaps;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.List;

import static com.brand.blockus.registry.content.BlockusBlocks.*;

public class Instance {
    public static void init() {
        FireBlock fire = (FireBlock) Blocks.FIRE;

        // General
        fire.setFlammable(WOODEN_FRAME, 30, 60);

        // Small hedges
        fire.setFlammable(OAK_HEDGE, 30, 60);
        fire.setFlammable(ACACIA_HEDGE, 30, 60);
        fire.setFlammable(BIRCH_HEDGE, 30, 60);
        fire.setFlammable(DARK_OAK_HEDGE, 30, 60);
        fire.setFlammable(JUNGLE_HEDGE, 30, 60);
        fire.setFlammable(SPRUCE_HEDGE, 30, 60);
        fire.setFlammable(MANGROVE_HEDGE, 30, 60);
        fire.setFlammable(WHITE_OAK_HEDGE, 30, 60);
        fire.setFlammable(AZALEA_HEDGE, 30, 60);
        fire.setFlammable(FLOWERING_AZALEA_HEDGE, 30, 60);

        // Paper
        fire.setFlammable(FRAMED_PAPER_BLOCK, 30, 60);
        fire.setFlammable(PAPER_WALL, 30, 60);
        fire.setFlammable(PAPER_BLOCK, 30, 60);
        fire.setFlammable(BURNT_PAPER_BLOCK, 5, 60);

        // Thatch
        fire.setFlammable(THATCH.block(), 60, 20);
        fire.setFlammable(THATCH.slab(), 60, 20);
        fire.setFlammable(THATCH.stairs(), 60, 20);

        // Timber frames
        for (TimberFrameBundle bundle : TimberFrameBundle.values()) {
            for (Block block : bundle.all()) {
                for (var entry : bundle.woodMap().entrySet()) {
                    if (!entry.getKey().data().isBurnable()) continue;
                    fire.setFlammable(block, 5, 20);
                }
            }
        }

        // Patterned wools
        for (WoolBundle bundle : WoolBundle.values()) {
            for (WoolBundle.WoolVariants blocks : bundle.colorMap().values()) {
                fire.setFlammable(blocks.block(), 30, 60);
                fire.setFlammable(blocks.stairs(), 30, 60);
                fire.setFlammable(blocks.slab(), 30, 60);
                fire.setFlammable(blocks.carpet(), 60, 20);
            }
        }

        // Wood set
        for (WoodBundle bundle : WoodBundle.values()) {
            if (bundle.burnable()) {
                fire.setFlammable(bundle.planks(), 5, 20);
                fire.setFlammable(bundle.stairs(), 5, 20);
                fire.setFlammable(bundle.slab(), 5, 20);
                fire.setFlammable(bundle.fence(), 5, 20);
                fire.setFlammable(bundle.fenceGate(), 5, 20);
            }
        }

        // White oak
        fire.setFlammable(WHITE_OAK_LOG, 5, 5);
        fire.setFlammable(STRIPPED_WHITE_OAK_LOG, 5, 5);
        fire.setFlammable(WHITE_OAK_WOOD, 5, 5);
        fire.setFlammable(STRIPPED_WHITE_OAK_WOOD, 5, 5);
        fire.setFlammable(WHITE_OAK_LEAVES, 30, 60);

        // Wooden mosaic
        for (var wood : WoodMaps.values()) {
            if (!wood.data().isBurnable()) continue;
            for (var woodMap : List.of(WOODEN_MOSAIC, MOSSY_PLANKS)) {
                var bundle = woodMap.get(wood.getId());
                if (bundle == null) continue;
                fire.setFlammable(bundle.block(), 5, 20);
                fire.setFlammable(bundle.stairs(), 5, 20);
                fire.setFlammable(bundle.slab(), 5, 20);

            }
        }

        // Herringbone planks
        for (var wood : WoodMaps.values()) {
            if (!wood.data().isBurnable()) continue;
            var herringbonePlanks = HERRINGBONE_PLANKS.bundle().get(wood.getId());
            if (herringbonePlanks != null) {
                fire.setFlammable(HERRINGBONE_PLANKS.bundle().get(wood.getId()), 5, 20);
            }
        }

        // Small log
        for (var wood : WoodMaps.values()) {
            if (!wood.data().isBurnable()) continue;
            var smallLogs = SMALL_LOGS.bundle().get(wood.getId());
            if (smallLogs != null) {
                fire.setFlammable(smallLogs, 5, 5);
            }
        }

        // Posts
        for (WoodenPostBundle bundle : WoodenPostBundle.values()) {
            for (var entry : bundle.woodMap().entrySet()) {
                if (entry == null) continue;
                if (!entry.getKey().data().isBurnable()) continue;
                WoodenPostBundle.WoodenPostVariants variants = entry.getValue();
                fire.setFlammable(variants.block(), 5, 5);
                fire.setFlammable(variants.stripped(), 5, 5);
            }
        }

        // Legacy blocks
        fire.setFlammable(LEGACY_LOG, 5, 5);
    }

    public static void flattenBlock(BlockEvent.BlockToolModificationEvent event) {
        if (event.getItemAbility() != ItemAbilities.SHOVEL_FLATTEN) return;

        BlockState state = event.getState();
        if (state.is(Blocks.DIRT_PATH)) {
            event.setFinalState(PATH.defaultBlockState());
        } else if (state.is(PATH)) {
            event.setFinalState(Blocks.DIRT.defaultBlockState());
        } else if (state.is(Blocks.SNOW_BLOCK)) {
            event.setFinalState(SNOW_PATH.defaultBlockState());
        }
    }
}
