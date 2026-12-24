package com.brand.blockus.registry.gamerule;

import com.brand.blockus.Blockus;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;
import net.minecraft.world.level.gamerules.GameRules;

public class BlockusGamerules {

    public static final GameRuleCategory BLOCKUS_CATEGORY = new GameRuleCategory(Blockus.id("blockus"));
    public static final GameRule<Boolean> ENABLE_ASPHALT_SPRINT = GameRules.registerBoolean("blockus:enable_asphalt_sprint", BLOCKUS_CATEGORY, true);

    public static void init() {

    }
}

