package com.brand.blockus.datagen.providers;

import com.brand.blockus.registry.content.BlockusBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;


public class VanillaRecipeOverride extends RecipeProvider.Runner {
    public VanillaRecipeOverride(PackOutput result, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(result, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registriesFuture, RecipeOutput output) {
        return new RecipeProvider(registriesFuture, output) {
            @Override
            public void buildRecipes() {
                shapeless(RecipeCategory.BUILDING_BLOCKS, Blocks.BAMBOO_PLANKS, 2).requires(Blocks.STRIPPED_BAMBOO_BLOCK).group("planks").unlockedBy(getHasName(Blocks.STRIPPED_BAMBOO_BLOCK), has(Blocks.STRIPPED_BAMBOO_BLOCK)).save(output);
                polished(RecipeCategory.BUILDING_BLOCKS, Blocks.END_STONE_BRICKS, BlockusBlocks.POLISHED_END_STONE.block());
                shaped(RecipeCategory.BUILDING_BLOCKS, Blocks.PURPUR_PILLAR, 2).define('#', Blocks.PURPUR_BLOCK).pattern("#").pattern("#").unlockedBy(getHasName(Blocks.PURPUR_BLOCK), has(Blocks.PURPUR_BLOCK)).save(output);
            }
        };
    }

    @Override
    public String getName() {
        return "Vanilla Recipes Override";
    }
}
