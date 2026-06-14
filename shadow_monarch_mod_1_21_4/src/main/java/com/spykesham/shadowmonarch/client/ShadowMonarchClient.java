package com.spykesham.shadowmonarch.client;

import net.fabricmc.api.ClientModInitializer;

public class ShadowMonarchClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        SystemKeybinds.register();
        SystemHologramRenderer.register();
        VoiceCommandManager.init();
    }
}
