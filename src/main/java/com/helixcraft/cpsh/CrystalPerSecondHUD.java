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

    private static int tickCounter = 0;

    @Override
    public void onInitializeClient() {
        LOGGER.info("Initializing Crystal Per Second HUD");

        config = HUDConfig.load();

        counter = new CrystalCounter();
        counter.setUseSmoothed(config.isSmoothedCps());
        hud = new CrystalHUD(counter);

        hud.setX(config.getX());
        hud.setY(config.getY());
        hud.setScale(config.getScale());

        new HUDKeyBinding().onInitializeClient();

        //? if >=26.1 {
        ClientTickEvents.END_LEVEL_TICK.register(clientLevel -> {
        //?} else {
        /*ClientTickEvents.END_WORLD_TICK.register(clientLevel -> {
        *///?}
            if (clientLevel == null) {
                counter.reset();
                return;
            }

            counter.update();
            tickCounter++;
            if (tickCounter >= 100) {
                saveConfig();
                tickCounter = 0;
            }
        //? if >=26.1 {
        });
        //?} else {
        /*});
        *///?}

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
