package com.spykesham.shadowmonarch.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class SystemKeybinds {
    private static KeyBinding openSystem;
    private static KeyBinding yesKey;
    private static KeyBinding noKey;
    private static KeyBinding voiceKey;

    public static void register() {
        openSystem = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.shadowmonarch.system",
            GLFW.GLFW_KEY_R,
            "category.shadowmonarch"
        ));

        yesKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.shadowmonarch.yes",
            GLFW.GLFW_KEY_Y,
            "category.shadowmonarch"
        ));

        noKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.shadowmonarch.no",
            GLFW.GLFW_KEY_N,
            "category.shadowmonarch"
        ));

        voiceKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.shadowmonarch.voice",
            GLFW.GLFW_KEY_V,
            "category.shadowmonarch"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(SystemKeybinds::onClientTick);
    }

    private static void onClientTick(MinecraftClient client) {
        if (client.player == null) return;

        while (openSystem.wasPressed()) {
            SystemHologramRenderer.showHologram = !SystemHologramRenderer.showHologram;
            client.player.sendMessage(Text.literal("§b[ SHADOW SYSTEM ] Hologram " + (SystemHologramRenderer.showHologram ? "opened." : "closed.")), true);
        }

        while (yesKey.wasPressed()) {
            client.player.networkHandler.sendChatCommand("system yes");
        }

        while (noKey.wasPressed()) {
            client.player.networkHandler.sendChatCommand("system no");
            client.setScreen(new FakeDeathScreen());
        }

        while (voiceKey.wasPressed()) {
            client.player.sendMessage(Text.literal("§b[ SHADOW SYSTEM ] Voice placeholder ready. Real mic bridge TODO."), true);
        }
    }
}
