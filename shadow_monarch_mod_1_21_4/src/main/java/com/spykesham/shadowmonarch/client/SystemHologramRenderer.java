package com.spykesham.shadowmonarch.client;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;

public class SystemHologramRenderer {
    public static boolean showHologram = false;
    public static boolean showAwakeningChoice = true;

    public static void register() {
        WorldRenderEvents.AFTER_TRANSLUCENT.register(context -> {
            if (!showHologram) return;

            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;

            MatrixStack matrices = context.matrixStack();
            Vec3d cameraPos = context.camera().getPos();
            Vec3d look = client.player.getRotationVec(1.0F);
            Vec3d hologramPos = client.player.getEyePos().add(look.multiply(1.8)).add(0, -0.15, 0);

            matrices.push();
            matrices.translate(
                hologramPos.x - cameraPos.x,
                hologramPos.y - cameraPos.y,
                hologramPos.z - cameraPos.z
            );

            matrices.multiply(context.camera().getRotation());
            matrices.multiply(new Quaternionf().rotateY((float) Math.PI));

            float scale = 0.015F;
            matrices.scale(-scale, -scale, scale);

            TextRenderer textRenderer = client.textRenderer;
            VertexConsumerProvider.Immediate consumers = client.getBufferBuilders().getEntityVertexConsumers();
            int light = 0xF000F0;

            if (showAwakeningChoice) {
                drawCentered(textRenderer, matrices, consumers, "━━━━━━━━ SHADOW SYSTEM ━━━━━━━━", 0, -90, 0x66CCFFFF, light);
                drawCentered(textRenderer, matrices, consumers, "You have met the condition.", 0, -68, 0xFFFFFFFF, light);
                drawCentered(textRenderer, matrices, consumers, "Do you want to become a Player?", 0, -48, 0xFFFFFFFF, light);
                drawCentered(textRenderer, matrices, consumers, "[ YES ] Awaken the Shadow System", 0, -20, 0xFF66FF88, light);
                drawCentered(textRenderer, matrices, consumers, "[ NO ] Reject the System", 0, 0, 0xFFFF5555, light);
                drawCentered(textRenderer, matrices, consumers, "Penalty for rejection:", 0, 28, 0xFFFFAA00, light);
                drawCentered(textRenderer, matrices, consumers, "Death in 0.2 seconds.", 0, 48, 0xFFFF3333, light);
                drawCentered(textRenderer, matrices, consumers, "Y = YES     N = NO", 0, 78, 0xFFAAAAFF, light);
                drawCentered(textRenderer, matrices, consumers, "━━━━━━━━━━━━━━━━━━━━━━━━━━━━", 0, 100, 0x66CCFFFF, light);
            } else {
                int hp = (int) client.player.getHealth();
                int maxHp = (int) client.player.getMaxHealth();
                drawCentered(textRenderer, matrices, consumers, "━━━━━━━━ SHADOW SYSTEM ━━━━━━━━", 0, -80, 0x66CCFFFF, light);
                drawCentered(textRenderer, matrices, consumers, "Rank: E Hunter", 0, -58, 0xFFFFFFAA, light);
                drawCentered(textRenderer, matrices, consumers, "Daily Quest: Day 1 / 50", 0, -38, 0xFFFFFFFF, light);
                drawCentered(textRenderer, matrices, consumers, "HP: " + hp + " / " + maxHp, 0, -18, 0xFFFF7777, light);
                drawCentered(textRenderer, matrices, consumers, "Totems: " + countTotems(client), 0, 2, 0xFFFFFF55, light);
                drawCentered(textRenderer, matrices, consumers, "Crystal Mastery: Lv. 1", 0, 22, 0xFF77DDFF, light);
                drawCentered(textRenderer, matrices, consumers, "Anchor Mastery: Lv. 1", 0, 42, 0xFFFF77FF, light);
                drawCentered(textRenderer, matrices, consumers, "Totem Mastery: Lv. 1", 0, 62, 0xFFFFDD55, light);
                drawCentered(textRenderer, matrices, consumers, "━━━━━━━━━━━━━━━━━━━━━━━━━━", 0, 84, 0x66CCFFFF, light);
            }

            consumers.draw();
            matrices.pop();
        });
    }

    private static void drawCentered(TextRenderer renderer, MatrixStack matrices, VertexConsumerProvider consumers, String text, int x, int y, int color, int light) {
        float width = renderer.getWidth(text);
        renderer.draw(
            Text.literal(text),
            x - width / 2,
            y,
            color,
            false,
            matrices.peek().getPositionMatrix(),
            consumers,
            TextRenderer.TextLayerType.SEE_THROUGH,
            0x55000000,
            light
        );
    }

    private static int countTotems(MinecraftClient client) {
        int count = 0;
        if (client.player == null) return 0;

        for (int i = 0; i < client.player.getInventory().size(); i++) {
            var stack = client.player.getInventory().getStack(i);
            if (stack.isOf(Items.TOTEM_OF_UNDYING)) {
                count += stack.getCount();
            }
        }
        return count;
    }
}
