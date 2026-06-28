package com.helixcraft.cpsh;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

//? if >=26.1 {
import net.minecraft.client.Minecraft;
//?} else {
/*import net.minecraft.client.MinecraftClient;
*///?}

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class HUDConfig {
    //? if >=26.1 {
    private static final File CONFIG_FILE = new File(
        Minecraft.getInstance().runDirectory,
        "config/crystal-per-second-hud.json"
    );
    //?} else {
    /*private static final File CONFIG_FILE = new File(
        MinecraftClient.getInstance().runDirectory,
        "config/crystal-per-second-hud.json"
    );
    *///?}

    private static final Gson GSON = new Gson();

    private float x = 0.95f;
    private float y = 0.5f;
    private float scale = 1.0f;
    private boolean visible = true;
    private boolean background = false;
    private boolean borders = false;
    private boolean textShadow = false;
    private boolean showCpsLabel = true;
    private boolean greenWhenActive = false;
    private boolean smoothedCps = false;

    public static HUDConfig load() {
        HUDConfig config = new HUDConfig();

        if (CONFIG_FILE.exists()) {
            try (FileReader reader = new FileReader(CONFIG_FILE)) {
                JsonObject json = GSON.fromJson(reader, JsonObject.class);
                if (json != null) {
                    config.x = json.has("x") ? json.get("x").getAsFloat() : 0.95f;
                    config.y = json.has("y") ? json.get("y").getAsFloat() : 0.5f;
                    config.scale = json.has("scale") ? json.get("scale").getAsFloat() : 1.0f;
                    config.visible = !json.has("visible") || json.get("visible").getAsBoolean();
                    config.background = !json.has("background") || json.get("background").getAsBoolean();
                    config.borders = !json.has("borders") || json.get("borders").getAsBoolean();
                    config.textShadow = !json.has("textShadow") || json.get("textShadow").getAsBoolean();
                    config.showCpsLabel = !json.has("showCpsLabel") || json.get("showCpsLabel").getAsBoolean();
                    config.greenWhenActive = !json.has("greenWhenActive") || json.get("greenWhenActive").getAsBoolean();
                    config.smoothedCps = json.has("smoothedCps") && json.get("smoothedCps").getAsBoolean();
                }
            } catch (IOException e) {
                CrystalPerSecondHUD.LOGGER.error("Failed to load config", e);
            }
        }

        return config;
    }

    public void save() {
        JsonObject json = new JsonObject();
        json.addProperty("x", x);
        json.addProperty("y", y);
        json.addProperty("scale", scale);
        json.addProperty("visible", visible);
        json.addProperty("background", background);
        json.addProperty("borders", borders);
        json.addProperty("textShadow", textShadow);
        json.addProperty("showCpsLabel", showCpsLabel);
        json.addProperty("greenWhenActive", greenWhenActive);
        json.addProperty("smoothedCps", smoothedCps);

        try {
            CONFIG_FILE.getParentFile().mkdirs();
            try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
                GSON.toJson(json, writer);
            }
        } catch (IOException e) {
            CrystalPerSecondHUD.LOGGER.error("Failed to save config", e);
        }
    }

    public float getX() { return x; }
    public void setX(float x) { this.x = x; }

    public float getY() { return y; }
    public void setY(float y) { this.y = y; }

    public float getScale() { return scale; }
    public void setScale(float scale) { this.scale = scale; }

    public boolean isVisible() { return visible; }
    public void setVisible(boolean visible) { this.visible = visible; }

    public boolean hasBackground() { return background; }
    public void setBackground(boolean background) { this.background = background; }

    public boolean hasBorders() { return borders; }
    public void setBorders(boolean borders) { this.borders = borders; }

    public boolean hasTextShadow() { return textShadow; }
    public void setTextShadow(boolean textShadow) { this.textShadow = textShadow; }

    public boolean showCpsLabel() { return showCpsLabel; }
    public void setShowCpsLabel(boolean show) { this.showCpsLabel = show; }

    public boolean greenWhenActive() { return greenWhenActive; }
    public void setGreenWhenActive(boolean green) { this.greenWhenActive = green; }

    public boolean isSmoothedCps() { return smoothedCps; }
    public void setSmoothedCps(boolean v) { this.smoothedCps = v; }
}
