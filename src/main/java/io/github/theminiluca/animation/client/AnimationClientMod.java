package io.github.theminiluca.animation.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AnimationClientMod implements ClientModInitializer {
    public static final String MOD_ID = "animation";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(ClassicSwingState::tick);
        LOGGER.info("Animation client mod loaded.");
    }
}
