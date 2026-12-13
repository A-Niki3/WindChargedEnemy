package org.niki3.wce.Event;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import org.niki3.wce.Config.CommonConfig;
import org.niki3.wce.Damage.WCEDamageSource;
import org.niki3.wce.Effect.WindBurstEffect;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

public class PlayerJumpHandler {
    // 死亡までのタイムラグ(tick) ※configから値取得する場合削除、0~20がベスト
    //private static final int EASTER_DELAY = 20;

    private final Map<UUID, Integer> pendingDeath = new HashMap<>();

    @SubscribeEvent
    public void onPlayerJump(LivingEvent.LivingJumpEvent event){
        if (!CommonConfig.EASTER.get()) return;

        if (!(event.getEntity() instanceof Player player)) return;

        if(!(player.level() instanceof ServerLevel serverLevel)) return;

        GameType gameType = player.gameMode();
        if(gameType == GameType.CREATIVE || gameType == GameType.SPECTATOR) return;

        if(player.getRandom().nextInt(100) >= CommonConfig.EASTER_CHANCE.getAsInt()) return;

        WindBurstEffect.spawn(player, serverLevel, 0D, 0.5D, 0D);

        if(CommonConfig.LAUNCH_RAG.getAsInt() <= 0){
            killPlayer(player, serverLevel);
        }else{
            pendingDeath.put(player.getUUID(), CommonConfig.LAUNCH_RAG.getAsInt());
        }
    }

    @SubscribeEvent
    public void onServerTick(ServerTickEvent.Post event){
        if(pendingDeath.isEmpty()) return;

        MinecraftServer server = event.getServer();

        pendingDeath.replaceAll((_, ticks) -> ticks - 1);

        pendingDeath.entrySet().removeIf(entry -> {
            if(entry.getValue() > 0) return false;

            Player player = server.getPlayerList().getPlayer(entry.getKey());

            ServerLevel serverLevel = (ServerLevel) Objects.requireNonNull(player).level();

            if(player.isAlive()){
                killPlayer(player, serverLevel);
            }

            return true;
        });
    }

    private void killPlayer(Player player, ServerLevel level){
        DamageSource source = WCEDamageSource.create(level);
        player.hurtServer(
                level,
                source,
                Float.MAX_VALUE
        );
    }
}
