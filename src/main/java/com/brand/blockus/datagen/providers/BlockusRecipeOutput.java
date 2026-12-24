package com.brand.blockus.datagen.providers;

import com.brand.blockus.Blockus;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.criterion.RecipeUnlockedTrigger;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Recipe;
import net.neoforged.neoforge.common.conditions.ICondition;
import org.jspecify.annotations.Nullable;

// saves every recipe under the blockus namespace, whatever the id of its result
public record BlockusRecipeOutput(RecipeOutput output) implements RecipeOutput {
    @Override
    public void accept(ResourceKey<Recipe<?>> id, Recipe<?> recipe, @Nullable AdvancementHolder advancement, ICondition... conditions) {
        ResourceKey<Recipe<?>> key = ResourceKey.create(Registries.RECIPE, Blockus.id(id.identifier().getPath()));
        output.accept(key, recipe, advancement == null ? null : rename(advancement, key), conditions);
    }

    private static AdvancementHolder rename(AdvancementHolder holder, ResourceKey<Recipe<?>> key) {
        Advancement advancement = holder.value();
        Advancement.Builder builder = Advancement.Builder.recipeAdvancement()
            .parent(advancement.parent().orElseThrow())
            .rewards(AdvancementRewards.Builder.recipe(key))
            .requirements(advancement.requirements());
        advancement.criteria().forEach((name, criterion) ->
            builder.addCriterion(name, name.equals("has_the_recipe") ? RecipeUnlockedTrigger.unlocked(key) : criterion));
        return builder.build(Blockus.id(holder.id().getPath()));
    }

    @Override
    public Advancement.Builder advancement() {
        return output.advancement();
    }

    @Override
    public void includeRootAdvancement() {
    }
}
