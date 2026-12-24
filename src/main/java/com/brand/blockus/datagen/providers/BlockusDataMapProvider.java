package com.brand.blockus.datagen.providers;

import com.brand.blockus.registry.content.bundles.*;
import com.brand.blockus.utils.helper.WoodMaps;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.*;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import static com.brand.blockus.registry.content.BlockusBlocks.*;

public class BlockusDataMapProvider extends DataMapProvider {
    public BlockusDataMapProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void gather(HolderLookup.Provider registries) {
        addFuels();
        addCompostables();
        addStrippables();
        addOxidizables();
    }

    private void addFuels() {
        fuel(Items.DRIED_KELP, 200);
        fuel(LEGACY_COAL_BLOCK, 16000);
        fuel(CHARCOAL_BLOCK, 16000);
        fuel(WOODEN_FRAME, 300);
        fuel(Items.PAPER, 100);
        fuel(PAPER_DOOR, 100);
        fuel(PAPER_TRAPDOOR, 150);
        fuel(FRAMED_PAPER_BLOCK, 300);
        fuel(PAPER_WALL, 150);
        fuel(PAPER_LAMP, 300);
        fuel(PAPER_BLOCK, 400);

        // Timber frames
        for (TimberFrameBundle bundle : TimberFrameBundle.values()) {
            if (bundle.woodMap().keySet().stream().noneMatch(wood -> wood.data().isBurnable())) continue;
            for (Block block : bundle.all()) {
                fuel(block, 300);
            }
        }

        // Patterned wools
        for (WoolBundle bundle : WoolBundle.values()) {
            for (WoolBundle.WoolVariants blocks : bundle.colorMap().values()) {
                fuel(blocks.stairs(), 100);
                fuel(blocks.slab(), 50);
            }
        }

        // Wood set
        for (WoodBundle bundle : WoodBundle.values()) {
            if (!bundle.burnable()) continue;
            fuel(bundle.fence(), 300);
            fuel(bundle.fenceGate(), 300);
            fuel(bundle.shelf(), 300);
        }

        // Wooden mosaic
        for (var wood : WoodMaps.values()) {
            if (!wood.data().isBurnable()) continue;
            for (var woodMap : List.of(WOODEN_MOSAIC, MOSSY_PLANKS)) {
                var bundle = woodMap.get(wood.getId());
                if (bundle == null) continue;
                fuel(bundle.block(), 300);
                fuel(bundle.stairs(), 300);
                fuel(bundle.slab(), 150);
            }
        }

        // Posts
        for (WoodenPostBundle bundle : WoodenPostBundle.values()) {
            for (var entry : bundle.woodMap().entrySet()) {
                if (!entry.getKey().data().isBurnable()) continue;
                fuel(entry.getValue().block(), 150);
                fuel(entry.getValue().stripped(), 150);
            }
        }
    }

    private void addCompostables() {
        compost(OAK_HEDGE, 0.30F);
        compost(ACACIA_HEDGE, 0.30F);
        compost(BIRCH_HEDGE, 0.30F);
        compost(DARK_OAK_HEDGE, 0.30F);
        compost(JUNGLE_HEDGE, 0.30F);
        compost(SPRUCE_HEDGE, 0.30F);
        compost(MANGROVE_HEDGE, 0.30F);
        compost(CHERRY_HEDGE, 0.30F);
        compost(PALE_OAK_HEDGE, 0.30F);
        compost(AZALEA_HEDGE, 0.30F);
        compost(WHITE_OAK_HEDGE, 0.30F);
        compost(WHITE_OAK_LEAVES, 0.30F);
        compost(WHITE_OAK_SAPLING, 0.30F);
        compost(LEGACY_SAPLING, 0.30F);
        compost(RAINBOW_PETALS, 0.30F);
        compost(Items.BAMBOO, 0.50F);
        compost(FLOWERING_AZALEA_HEDGE, 0.50F);
        compost(MOSS_HEDGE, 0.65F);
        compost(PALE_MOSS_HEDGE, 0.65F);
        compost(RAINBOW_ROSE, 0.65F);
        compost(THATCH.slab(), 0.65F);
        compost(THATCH.block(), 0.75F);
        compost(THATCH.stairs(), 0.75F);
        compost(WARPED_HEDGE, 0.85F);
        compost(CRIMSON_HEDGE, 0.85F);
        compost(COOKIE_BLOCK, 1.0F);
    }

    private void addStrippables() {
        strip(WHITE_OAK_LOG, STRIPPED_WHITE_OAK_LOG);
        strip(WHITE_OAK_WOOD, STRIPPED_WHITE_OAK_WOOD);
        for (WoodenPostBundle bundle : WoodenPostBundle.values()) {
            for (WoodenPostBundle.WoodenPostVariants variants : bundle.woodMap().values()) {
                strip(variants.block(), variants.stripped());
            }
        }
    }

    private void addOxidizables() {
        addCopper(COPPER_BRICKS, EXPOSED_COPPER_BRICKS, WEATHERED_COPPER_BRICKS, OXIDIZED_COPPER_BRICKS);
        addCopper(COPPER_TUFF_BRICKS, EXPOSED_COPPER_TUFF_BRICKS, WEATHERED_COPPER_TUFF_BRICKS, OXIDIZED_COPPER_TUFF_BRICKS);
        for (CopperBundle bundle : List.of(COPPER_LANTERN_BLOCK, COPPER_GATE)) {
            bundle.getOxidizingMap().forEach(this::oxidize);
            bundle.getWaxingMap().forEach(this::wax);
        }
    }

    private void addCopper(CopperBSSWBundle... stages) {
        for (int i = 0; i < stages.length; i++) {
            CopperBSSWBundle stage = stages[i];
            Map.of(
                stage.block(), stage.blockWaxed(),
                stage.stairs(), stage.stairsWaxed(),
                stage.slab(), stage.slabWaxed(),
                stage.wall(), stage.wallWaxed()
            ).forEach(this::wax);

            if (i + 1 == stages.length) continue;
            CopperBSSWBundle next = stages[i + 1];
            oxidize(stage.block(), next.block());
            oxidize(stage.stairs(), next.stairs());
            oxidize(stage.slab(), next.slab());
            oxidize(stage.wall(), next.wall());
        }
    }

    private void fuel(ItemLike item, int burnTime) {
        builder(NeoForgeDataMaps.FURNACE_FUELS).add(item.asItem().builtInRegistryHolder(), new FurnaceFuel(burnTime), false);
    }

    private void compost(ItemLike item, float chance) {
        builder(NeoForgeDataMaps.COMPOSTABLES).add(item.asItem().builtInRegistryHolder(), new Compostable(chance), false);
    }

    private void strip(Block block, Block stripped) {
        builder(NeoForgeDataMaps.STRIPPABLES).add(block.builtInRegistryHolder(), new Strippable(stripped), false);
    }

    private void oxidize(Block block, Block next) {
        builder(NeoForgeDataMaps.OXIDIZABLES).add(block.builtInRegistryHolder(), new Oxidizable(next), false);
    }

    private void wax(Block block, Block waxed) {
        builder(NeoForgeDataMaps.WAXABLES).add(block.builtInRegistryHolder(), new Waxable(waxed), false);
    }
}
