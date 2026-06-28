package com.helixcraft.cpsh.mixin;

import com.helixcraft.cpsh.CrystalHUD;
import com.helixcraft.cpsh.CrystalPerSecondHUD;

//? if >=26.1 {
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
//?} else {
/*import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
*///?}

//? if <26.1 {
import net.minecraft.client.render.RenderTickCounter;
//?}

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if >=26.1 {
@Mixin(Gui.class)
//?} elif >=1.21.4 {
/*@Mixin(InGameHud.class)
*///?} else {
/*@Mixin(InGameHud.class)
*///?}
public abstract class InGameHudMixin {

    //? if >=26.1 {
    @Inject(
        at = @At("TAIL"),
        method = "render(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V"
    )
    private void onRender(GuiGraphics drawContext, net.minecraft.client.DeltaTracker tickCounter, CallbackInfo ci) {
        Minecraft client = Minecraft.getInstance();
    //?} elif >=1.21 {
    /*@Inject(
        at = @At("TAIL"),
        method = "render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V"
    )
    private void onRender(DrawContext drawContext, RenderTickCounter tickCounter, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
    *///?} else {
    /*@Inject(
        at = @At("TAIL"),
        method = "render(Lnet/minecraft/client/gui/DrawContext;F)V"
    )
    private void onRender(DrawContext drawContext, float tickCounter, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
    *///?}
        //? if >=26.1 {
        if (!client.options.hideGui && client.player != null) {
        //?} else {
        /*if (!client.options.hudHidden && client.player != null) {
        *///?}
            CrystalHUD hud = CrystalPerSecondHUD.getHUD();
            if (hud != null) {
                hud.render(drawContext, tickCounter);
            }
        }
    }
}
