package com.helixcraft.cpsh;

//? if >=26.1 {
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
//?} elif >=1.21.9 {
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.KeyBinding.Category;
import net.minecraft.util.Identifier;
//?} else {
/*import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
*///?}
import org.lwjgl.glfw.GLFW;

public class HUDKeyBinding {
    //? if >=26.1 {
    public static KeyMapping openEditor;
    //?} else {
    /*public static KeyBinding openEditor;
    *///?}

    public void onInitializeClient() {
        //? if >=26.1 {
        openEditor = KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                "key.crystal-per-second-hud.editor",
                GLFW.GLFW_KEY_H,
                "key.category.crystal-per-second-hud"
            )
        );
        //?} elif >=1.21.9 {
        /*openEditor = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.crystal-per-second-hud.editor",
                GLFW.GLFW_KEY_H,
                new KeyBinding.Category(Identifier.of("key.category.crystal-per-second-hud"))
            )
        );
        *///?} else {
        /*openEditor = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.crystal-per-second-hud.editor",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_H,
                "key.category.crystal-per-second-hud"
            )
        );
        *///?}

        net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.END_CLIENT_TICK.register(client -> {
            //? if >=26.1 {
            if (openEditor.consumeClick()) {
                if (client.screen instanceof HUDEditorScreen) {
            //?} else {
            /*if (openEditor.wasPressed()) {
                if (client.currentScreen instanceof HUDEditorScreen) {
            *///?}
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
