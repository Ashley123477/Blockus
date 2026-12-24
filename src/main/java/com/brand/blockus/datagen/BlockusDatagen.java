package com.brand.blockus.datagen;

import com.brand.blockus.Blockus;
import com.brand.blockus.datagen.providers.*;
import com.brand.blockus.worldgen.BlockusWorldgenFeatures;
import com.brand.blockus.worldgen.BlockusWorldgenProvider;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.List;
import java.util.Set;

public class BlockusDatagen {
    public static void gatherData(GatherDataEvent.Client event) {
        event.createDatapackRegistryObjects(new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, BlockusWorldgenProvider::bootstrapConfiguredFeatures)
            .add(Registries.PLACED_FEATURE, BlockusWorldgenProvider::bootstrapPlacedFeatures)
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, BlockusWorldgenFeatures::bootstrap), Set.of(Blockus.MOD_ID));

        event.createProvider(BlockusRecipeProvider::new);
        event.createProvider(VanillaRecipeOverride::new);
        event.createBlockAndItemTags(BlockusBlockTagProvider::new, BlockusItemTagProvider::new);
        event.createProvider(BlockusDataMapProvider::new);
        event.createProvider((output, registries) -> new LootTableProvider(output, Set.of(),
            List.of(new LootTableProvider.SubProviderEntry(BlockusBlockLootTableProvider::new, LootContextParamSets.BLOCK)), registries));
        event.createProvider(BlockusLangEnProvider::new);
        event.createProvider(BlockusModelProvider::new);
    }
}
