package com.brand.blockus;

import com.brand.blockus.datagen.BlockusDatagen;
import com.brand.blockus.registry.content.BlockusBlocks;
import com.brand.blockus.registry.content.BlockusEntities;
import com.brand.blockus.utils.helper.BoatTypes;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.model.object.boat.RaftModel;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.RaftRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

import java.util.List;

@Mod(value = Blockus.MOD_ID, dist = Dist.CLIENT)
public class BlockusClient {

    public BlockusClient(IEventBus modBus) {
        modBus.addListener(BlockusClient::registerBlockColors);
        modBus.addListener(BlockusClient::registerLayers);
        modBus.addListener(BlockusClient::registerRenderers);
        modBus.addListener(BlockusDatagen::gatherData);
    }

    private static void registerBlockColors(RegisterColorHandlersEvent.BlockTintSources event) {
        event.register(List.of(BlockTintSources.constant(-10380959)), BlockusBlocks.SPRUCE_HEDGE, BlockusBlocks.POTTED_SPRUCE.block());
        event.register(List.of(BlockTintSources.constant(-8345771)), BlockusBlocks.BIRCH_HEDGE, BlockusBlocks.POTTED_BIRCH.block());
        event.register(List.of(BlockTintSources.foliage()),
            BlockusBlocks.OAK_HEDGE, BlockusBlocks.JUNGLE_HEDGE, BlockusBlocks.ACACIA_HEDGE, BlockusBlocks.DARK_OAK_HEDGE, BlockusBlocks.MANGROVE_HEDGE,
            BlockusBlocks.POTTED_OAK.block(), BlockusBlocks.POTTED_JUNGLE.block(), BlockusBlocks.POTTED_ACACIA.block(), BlockusBlocks.POTTED_DARK_OAK.block(), BlockusBlocks.POTTED_MANGROVE.block());
        event.register(List.of(BlockTintSources.grass()), BlockusBlocks.POTTED_LARGE_FERN.block());
        event.register(List.of(BlockTintSources.constant(-1), BlockTintSources.grass()), BlockusBlocks.RAINBOW_PETALS);
    }

    private static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(modelLayer(BoatTypes.WHITE_OAK.boatLayer), BoatModel::createBoatModel);
        event.registerLayerDefinition(modelLayer(BoatTypes.WHITE_OAK.chestBoatLayer), BoatModel::createChestBoatModel);
        event.registerLayerDefinition(modelLayer(BoatTypes.CHARRED.boatLayer), BoatModel::createBoatModel);
        event.registerLayerDefinition(modelLayer(BoatTypes.CHARRED.chestBoatLayer), BoatModel::createChestBoatModel);
        event.registerLayerDefinition(modelLayer(BoatTypes.RAW_BAMBOO.raftLayer), RaftModel::createRaftModel);
        event.registerLayerDefinition(modelLayer(BoatTypes.RAW_BAMBOO.chestRaftLayer), RaftModel::createChestRaftModel);
    }

    private static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(BlockusEntities.WHITE_OAK_BOAT, context -> new BoatRenderer(context, modelLayer(BoatTypes.WHITE_OAK.boatLayer)));
        event.registerEntityRenderer(BlockusEntities.WHITE_OAK_CHEST_BOAT, context -> new BoatRenderer(context, modelLayer(BoatTypes.WHITE_OAK.chestBoatLayer)));
        event.registerEntityRenderer(BlockusEntities.CHARRED_BOAT, context -> new BoatRenderer(context, modelLayer(BoatTypes.CHARRED.boatLayer)));
        event.registerEntityRenderer(BlockusEntities.CHARRED_CHEST_BOAT, context -> new BoatRenderer(context, modelLayer(BoatTypes.CHARRED.chestBoatLayer)));
        event.registerEntityRenderer(BlockusEntities.RAW_BAMBOO_RAFT, context -> new RaftRenderer(context, modelLayer(BoatTypes.RAW_BAMBOO.raftLayer)));
        event.registerEntityRenderer(BlockusEntities.RAW_BAMBOO_CHEST_RAFT, context -> new RaftRenderer(context, modelLayer(BoatTypes.RAW_BAMBOO.chestRaftLayer)));
    }

    private static ModelLayerLocation modelLayer(String name) {
        return new ModelLayerLocation(Blockus.id(name), "main");
    }
}
