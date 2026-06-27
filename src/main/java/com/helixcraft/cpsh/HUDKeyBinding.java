package com.helixcraft.cpsh;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class HUDKeyBinding {
    public static KeyBinding openEditor;

    public void onInitializeClient() {
        openEditor = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.crystal-per-second-hud.editor",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_H,
                "key.category.crystal-per-second-hud"
            )
        );

        net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (openEditor.wasPressed()) {
                if (client.currentScreen instanceof HUDEditorScreen) {
                    client.setScreen(null);
                } else {
                    CrystalCounter counter = CrystalPerSecondHUD.getCounter();
                    CrystalHUD hud = CrystalPerSecondHUD.getHUD();
                    if (counter != null && hud != null) {
                        client.setScreen(new HUDEditorScreen(hud, counter));
                    }
                }
            }
        });
    }
}