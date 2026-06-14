package com.spykesham.shadowmonarch.events;

import com.spykesham.shadowmonarch.player.MonarchData;
import com.spykesham.shadowmonarch.player.MonarchDataStore;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.block.Blocks;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;

public class CombatProgressEvents {
    public static void register() {
        UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {
            if (world.isClient) return ActionResult.PASS;
            if (!(player instanceof ServerPlayerEntity serverPlayer)) return ActionResult.PASS;

            MonarchData data = MonarchDataStore.get(serverPlayer.getUuid());
            if (!data.awakened || data.systemDisabled) return ActionResult.PASS;

            var stack = player.getStackInHand(hand);
            var clickedBlock = world.getBlockState(hitResult.getBlockPos());

            if (stack.isOf(Items.END_CRYSTAL)) {
                data.addCrystalXp(3);
                data.addHunterXp(1);
                data.crystalsPlacedToday++;
                serverPlayer.sendMessage(Text.literal("§b+3 Crystal Mastery XP"), true);
            }

            if (clickedBlock.isOf(Blocks.RESPAWN_ANCHOR) || stack.isOf(Items.GLOWSTONE)) {
                data.addAnchorXp(4);
                data.addHunterXp(1);
                data.anchorsUsedToday++;
                serverPlayer.sendMessage(Text.literal("§d+4 Anchor Mastery XP"), true);
            }

            if (stack.isOf(Items.TOTEM_OF_UNDYING)) {
                data.addTotemXp(2);
                serverPlayer.sendMessage(Text.literal("§e+2 Totem Mastery XP"), true);
            }

            return ActionResult.PASS;
        });
    }
}
