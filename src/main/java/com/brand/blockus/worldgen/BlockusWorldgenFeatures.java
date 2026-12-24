package com.brand.blockus.worldgen;

import com.brand.blockus.Blockus;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import static com.brand.blockus.worldgen.BlockusWorldgenProvider.*;


public class BlockusWorldgenFeatures {
    public static void bootstrap(BootstrapContext<BiomeModifier> context) {
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        HolderSet<Biome> overworld = biomes.getOrThrow(BiomeTags.IS_OVERWORLD);
        HolderSet<Biome> plains = biomes.getOrThrow(Tags.Biomes.IS_PLAINS);

        addOre(context, overworld, PLACED_LIMESTONE_UPPER);
        addOre(context, overworld, PLACED_LIMESTONE_LOWER);
        addOre(context, overworld, PLACED_MARBLE);
        addOre(context, overworld, PLACED_BLUESTONE);
        addOre(context, overworld, PLACED_VIRIDITE);
        addOre(context, HolderSet.direct(biomes::getOrThrow, Biomes.DEEP_DARK), PLACED_VIRIDITE_EXTRA);

        addVegetation(context, HolderSet.direct(biomes::getOrThrow, Biomes.FOREST, Biomes.DARK_FOREST, Biomes.FLOWER_FOREST), PLACED_WHITE_OAK);
        addVegetation(context, HolderSet.direct(biomes::getOrThrow, Biomes.FOREST, Biomes.FLOWER_FOREST), PLACED_FALLEN_WHITE_OAK);
        addVegetation(context, plains, PLACED_WHITE_OAK_RARE);
        addVegetation(context, "fallen_white_oak_plains", plains, PLACED_FALLEN_WHITE_OAK);

        addVegetation(context, biomes.getOrThrow(Tags.Biomes.IS_FLOWER_FOREST), PLACED_RAINBOW_ROSE);
        addVegetation(context, "rainbow_rose_meadow", HolderSet.direct(biomes::getOrThrow, Biomes.MEADOW), PLACED_RAINBOW_ROSE);
    }

    private static void addOre(BootstrapContext<BiomeModifier> context, HolderSet<Biome> biomes, ResourceKey<PlacedFeature> feature) {
        add(context, feature.identifier().getPath(), biomes, GenerationStep.Decoration.UNDERGROUND_ORES, feature);
    }

    private static void addVegetation(BootstrapContext<BiomeModifier> context, HolderSet<Biome> biomes, ResourceKey<PlacedFeature> feature) {
        addVegetation(context, feature.identifier().getPath(), biomes, feature);
    }

    private static void addVegetation(BootstrapContext<BiomeModifier> context, String name, HolderSet<Biome> biomes, ResourceKey<PlacedFeature> feature) {
        add(context, name, biomes, GenerationStep.Decoration.VEGETAL_DECORATION, feature);
    }

    private static void add(BootstrapContext<BiomeModifier> context, String name, HolderSet<Biome> biomes, GenerationStep.Decoration step, ResourceKey<PlacedFeature> feature) {
        HolderSet<PlacedFeature> features = HolderSet.direct(context.lookup(Registries.PLACED_FEATURE).getOrThrow(feature));
        context.register(ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, Blockus.id(name)), new BiomeModifiers.AddFeaturesBiomeModifier(biomes, features, step));
    }
}
