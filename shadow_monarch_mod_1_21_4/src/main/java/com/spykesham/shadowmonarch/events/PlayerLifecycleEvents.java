package com.spykesham.shadowmonarch.events;

import com.spykesham.shadowmonarch.player.MonarchData;
import com.spykesham.shadowmonarch.player.MonarchDataStore;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

public class PlayerLifecycleEvents {
    public static void register() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayerEntity player = handler.getPlayer();
            MonarchData data = MonarchDataStore.get(player.getUuid());

            if (data.systemDisabled) {
                player.sendMessage(Text.literal("§7[ SHADOW SYSTEM ] The System is inactive for you."));
                return;
            }

            if (!data.awakened && !data.choicePending) {
                player.sendMessage(Text.literal("§b[ SHADOW SYSTEM ] §fDie once to meet the awakening condition."));
            }

            if (data.choicePending) {
                player.sendMessage(Text.literal("§b[ SHADOW SYSTEM ] §fUse /system yes or /system no."));
            }

            if (data.awakened) {
                player.sendMessage(Text.literal("§b[ SHADOW SYSTEM ] §fDaily Quest Day " + data.dailyDay + " / 50 assigned."));
            }
        });

        ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {
            if (!(entity instanceof ServerPlayerEntity player)) return;

            MonarchData data = MonarchDataStore.get(player.getUuid());

            if (!data.awakened && !data.systemDisabled) {
                data.hasDiedOnce = true;
                data.choicePending = true;

                player.sendMessage(Text.literal("§b[ SHADOW SYSTEM ] §fCondition completed."));
                player.sendMessage(Text.literal("§b[ SHADOW SYSTEM ] §fAfter respawn, choose YES or NO."));
            }
        });
    }
}
