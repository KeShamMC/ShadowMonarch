package com.spykesham.shadowmonarch.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.text.Text;

public class VoiceCommandManager {
    public static MicMode micMode = MicMode.OFF;

    public static void init() {
        // Starter placeholder.
        // Real speech recognition should be added later using a local speech-to-text bridge.
        // Keep mic OFF by default for privacy.
    }

    public static void setMode(MicMode mode) {
        micMode = mode;
    }

    public static void handleRecognizedText(String text) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;

        String command = text.toLowerCase().trim();

        switch (command) {
            case "yes" -> client.player.networkHandler.sendChatCommand("system yes");
            case "no" -> client.player.networkHandler.sendChatCommand("system no");
            case "open system" -> SystemHologramRenderer.showHologram = true;
            case "close system" -> SystemHologramRenderer.showHologram = false;
            case "show stats" -> client.player.networkHandler.sendChatCommand("system stats");
            case "show daily quest", "show quest" -> client.player.networkHandler.sendChatCommand("system daily");
            case "open inventory", "open inv" -> client.setScreen(new InventoryScreen(client.player));
            default -> client.player.sendMessage(Text.literal("§7[ SHADOW SYSTEM ] Unknown voice command: " + text), true);
        }
    }
}
