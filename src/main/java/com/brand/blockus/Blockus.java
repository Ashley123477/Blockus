package com.brand.blockus;

import com.brand.blockus.itemgroups.BlockusItemGroups;
import com.brand.blockus.registry.BlockusAliases;
import com.brand.blockus.registry.content.BlockusBlocks;
import com.brand.blockus.registry.content.BlockusEntities;
import com.brand.blockus.registry.content.BlockusItems;
import com.brand.blockus.registry.content.bundles.ColoredTilesBundle;
import com.brand.blockus.registry.content.bundles.WoodBundle;
import com.brand.blockus.registry.effect.BlockusEffects;
import com.brand.blockus.registry.gamerule.BlockusGamerules;
import com.brand.blockus.worldgen.foliage.BlockusFoliagePlacerType;
import com.google.common.reflect.Reflection;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.event.RegisterGameRuleCategoryEvent;
import net.neoforged.neoforge.registries.RegisterEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(Blockus.MOD_ID)
public class Blockus {
    public static final String MOD_ID = "blockus";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public Blockus(IEventBus modBus) {
        // every registry is still open during the block event
        modBus.addListener(RegisterEvent.class, event -> {
            if (event.getRegistryKey().equals(Registries.BLOCK)) {
                registerContent();
            }
        });
        modBus.addListener(RegisterGameRuleCategoryEvent.class, event -> event.register(BlockusGamerules.BLOCKUS_CATEGORY));
        modBus.addListener(Blockus::addBlockEntityBlocks);
        modBus.addListener(FMLCommonSetupEvent.class, event -> event.enqueueWork(Instance::init));
        NeoForge.EVENT_BUS.addListener(Instance::flattenBlock);
    }

    public static Identifier id(String name) {
        return Identifier.fromNamespaceAndPath(MOD_ID, name);
    }

    private static void registerContent() {
        BlockusBlocks.init();
        BlockusItems.init();
        BlockusEntities.init();
        ColoredTilesBundle.init();
        BlockusEffects.init();
        BlockusFoliagePlacerType.init();
        BlockusGamerules.init();
        BlockusItemGroups.init();
        BlockusAliases.init();
    }

    private static void addBlockEntityBlocks(BlockEntityTypeAddBlocksEvent event) {
        for (WoodBundle woodBundle : WoodBundle.values()) {
            event.modify(BlockEntityType.SIGN, woodBundle.standingSign(), woodBundle.wallSign());
            event.modify(BlockEntityType.HANGING_SIGN, woodBundle.ceilingHangingSign(), woodBundle.wallHangingSign());
            event.modify(BlockEntityType.SHELF, woodBundle.shelf());
        }
    }
}
