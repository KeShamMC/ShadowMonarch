package com.spykesham.shadowmonarch.command;

import com.spykesham.shadowmonarch.player.MonarchData;
import com.spykesham.shadowmonarch.player.MonarchDataStore;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

import static net.minecraft.server.command.CommandManager.literal;

public class SystemCommand {
    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(literal("system")
                .executes(context -> {
                    ServerPlayerEntity player = context.getSource().getPlayer();
                    showStats(player);
                    return 1;
                })
                .then(literal("yes").executes(context -> {
                    ServerPlayerEntity player = context.getSource().getPlayer();
                    chooseYes(player);
                    return 1;
                }))
                .then(literal("no").executes(context -> {
                    ServerPlayerEntity player = context.getSource().getPlayer();
                    chooseNo(player);
                    return 1;
                }))
                .then(literal("stats").executes(context -> {
                    ServerPlayerEntity player = context.getSource().getPlayer();
                    showStats(player);
                    return 1;
                }))
                .then(literal("daily").executes(context -> {
                    ServerPlayerEntity player = context.getSource().getPlayer();
                    showDaily(player);
                    return 1;
                }))
                .then(literal("open").executes(context -> {
                    ServerPlayerEntity player = context.getSource().getPlayer();
                    player.sendMessage(Text.literal("§b[ SHADOW SYSTEM ] Press R to open private hologram."));
                    return 1;
                }))
            );
        });
    }

    private static void chooseYes(ServerPlayerEntity player) {
        MonarchData data = MonarchDataStore.get(player.getUuid());

        if (data.systemDisabled) {
            player.sendMessage(Text.literal("§c[ SHADOW SYSTEM ] The System is disabled for you."));
            return;
        }

        if (!data.choicePending) {
            player.sendMessage(Text.literal("§c[ SHADOW SYSTEM ] No awakening choice pending."));
            return;
        }

        data.choicePending = false;
        data.awakened = true;
        data.systemDisabled = false;
        data.dailyDay = 1;
        data.dailyCompleted = false;

        player.sendMessage(Text.literal("§b━━━━━━━━ SHADOW SYSTEM ━━━━━━━━"));
        player.sendMessage(Text.literal("§fChoice accepted."));
        player.sendMessage(Text.literal("§6You are now a Player."));
        player.sendMessage(Text.literal("§eRank: E-Rank Hunter"));
        player.sendMessage(Text.literal("§bDaily Quest Day 1 assigned."));
        player.sendMessage(Text.literal("§b━━━━━━━━━━━━━━━━━━━━━━━━━━━━"));
    }

    private static void chooseNo(ServerPlayerEntity player) {
        MonarchData data = MonarchDataStore.get(player.getUuid());

        if (!data.choicePending) {
            player.sendMessage(Text.literal("§c[ SHADOW SYSTEM ] No awakening choice pending."));
            return;
        }

        data.choicePending = false;
        data.awakened = false;
        data.systemDisabled = true;

        player.sendMessage(Text.literal("§c[ SHADOW SYSTEM ] Choice rejected."));
        player.sendMessage(Text.literal("§7The System has left you."));
        player.sendMessage(Text.literal("§cFake death screen is client-side TODO."));
    }

    private static void showStats(ServerPlayerEntity player) {
        MonarchData data = MonarchDataStore.get(player.getUuid());

        if (data.choicePending) {
            player.sendMessage(Text.literal("§b━━━━━━━━ SHADOW SYSTEM ━━━━━━━━"));
            player.sendMessage(Text.literal("§fYou have met the condition."));
            player.sendMessage(Text.literal("§fDo you want to become a Player?"));
            player.sendMessage(Text.literal("§a/system yes §7= Awaken the Shadow System"));
            player.sendMessage(Text.literal("§c/system no §7= Reject the System"));
            player.sendMessage(Text.literal("§cPenalty for rejection: Death in 0.2 seconds."));
            player.sendMessage(Text.literal("§b━━━━━━━━━━━━━━━━━━━━━━━━━━━━"));
            return;
        }

        if (!data.awakened || data.systemDisabled) {
            player.sendMessage(Text.literal("§c[ SHADOW SYSTEM LOCKED ] Die once to awaken."));
            return;
        }

        player.sendMessage(Text.literal("§b━━━━━━━━ SHADOW STATS ━━━━━━━━"));
        player.sendMessage(Text.literal("§fRank: §6" + data.rank()));
        player.sendMessage(Text.literal("§fHunter Level: §a" + data.hunterLevel));
        player.sendMessage(Text.literal("§bCrystal Mastery: Lv. " + data.crystalLevel));
        player.sendMessage(Text.literal("§dAnchor Mastery: Lv. " + data.anchorLevel));
        player.sendMessage(Text.literal("§eTotem Mastery: Lv. " + data.totemLevel));
        player.sendMessage(Text.literal("§aSurvival Mastery: Lv. " + data.survivalLevel));
        player.sendMessage(Text.literal("§b━━━━━━━━━━━━━━━━━━━━━━━━━━"));
    }

    private static void showDaily(ServerPlayerEntity player) {
        MonarchData data = MonarchDataStore.get(player.getUuid());

        if (!data.awakened || data.systemDisabled) {
            player.sendMessage(Text.literal("§c[ SHADOW SYSTEM LOCKED ] Awaken first."));
            return;
        }

        player.sendMessage(Text.literal("§b[ DAILY QUEST ] Day " + data.dailyDay + " / 50"));
        player.sendMessage(Text.literal("§fComplete today’s CPvP task to progress."));
        player.sendMessage(Text.literal("§7Crystals today: " + data.crystalsPlacedToday));
        player.sendMessage(Text.literal("§7Anchors today: " + data.anchorsUsedToday));
    }
}
