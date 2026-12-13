package org.niki3.wce.Config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class CommonConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue ENABLED =
            BUILDER
                    .comment("WindChargedEnemyの有効化")
                    .translation("wce.configuration.enabled")
                    .define("enabled", true);

    public static final ModConfigSpec.IntValue DEFAULT_CHANCE =
            BUILDER
                    .comment("発生確率のデフォルト値設定")
                    .translation("wce.configuration.default_chance")
                    .defineInRange("defaultChance", 50, 0,100);

    public static final ModConfigSpec.BooleanValue PVP =
            BUILDER
                    .comment("PvPモードの有効化")
                    .translation("wce.configuration.pvp")
                    .define("disabled",false);

    public static final ModConfigSpec.IntValue PVP_CHANCE =
            BUILDER
                    .comment("PvPモードでのウィンドチャージ発生確率")
                    .translation("wce.configuration.pvp_chance")
                    .defineInRange("PvPChance",0, 0, 100);

    public static final ModConfigSpec.BooleanValue EASTER =
            BUILDER
                    .comment("イースターモードを有効化します")
                    .translation("wce.configuration.easter")
                    .define("disabled", false);

    public static final ModConfigSpec.IntValue EASTER_CHANCE =
            BUILDER
                    .comment("イースターモードの発生確率")
                    .translation("wce.configuration.easter_chance")
                    .defineInRange("easterChance",66,0,100);

    public static final ModConfigSpec.IntValue LAUNCH_RAG =
            BUILDER
                    .comment("イースターモードの発射ラグ")
                    .translation("wce.configuration.launch_rag")
                    .defineInRange("launch",20, 0, 20);

    public static final ModConfigSpec.BooleanValue HARD_CRAFT =
            BUILDER
                    .comment("イースターモードの難易度アップ項目")
                    .translation("wce.configuration.hard_craft")
                    .define("disabled", false);

    public static final ModConfigSpec SPEC = BUILDER.build();
}
