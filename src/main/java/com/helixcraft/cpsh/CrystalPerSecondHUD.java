package com.helixcraft.cpsh;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CrystalPerSecondHUD implements ClientModInitializer {
    public static final String MOD_ID = "crystal-per-second-hud";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static CrystalCounter counter;
    private static CrystalHUD hud;
    private static HUDConfig config;

    private static long lastUpdate = 0;

    @Override
    public void onInitializeClient() {
        LOGGER.info("Initializing Crystal Per Second HUD");

        config = HUDConfig.load();

        counter = new CrystalCounter();
        hud = new CrystalHUD(counter);

        hud.setX(config.getX());
        hud.setY(config.getY());
        hud.setScale(config.getScale());

        new HUDKeyBinding().onInitializeClient();

        ClientTickEvents.END_WORLD_TICK.register(clientLevel -> {
            if (clientLevel == null) {
                counter.reset();
                return;
            }

            long now = System.currentTimeMillis();
            if (now - lastUpdate >= CrystalCounter.UPDATE_INTERVAL_MS) {
                counter.update();
                lastUpdate = now;
            }

            if (now % 5000 < CrystalCounter.UPDATE_INTERVAL_MS) {
                saveConfig();
            }
        });

        LOGGER.info("Crystal Per Second HUD initialized successfully");
    }

    public static void saveConfig() {
        if (config != null && hud != null) {
            config.setX(hud.getX());
            config.setY(hud.getY());
            config.setScale(hud.getScale());
            config.save();
        }
    }

    public static CrystalCounter getCounter() {
        return counter;
    }

    public static CrystalHUD getHUD() {
        return hud;
    }

    public static HUDConfig getConfig() {
        return config;
    }

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }
}
