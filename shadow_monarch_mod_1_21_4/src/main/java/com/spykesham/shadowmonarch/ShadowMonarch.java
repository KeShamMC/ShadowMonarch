package com.spykesham.shadowmonarch;

import com.spykesham.shadowmonarch.command.SystemCommand;
import com.spykesham.shadowmonarch.events.CombatProgressEvents;
import com.spykesham.shadowmonarch.events.PlayerLifecycleEvents;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ShadowMonarch implements ModInitializer {
    public static final String MOD_ID = "shadowmonarch";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        PlayerLifecycleEvents.register();
        CombatProgressEvents.register();
        SystemCommand.register();
        LOGGER.info("Shadow Monarch loaded.");
    }
}
