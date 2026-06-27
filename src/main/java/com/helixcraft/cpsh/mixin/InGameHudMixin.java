package com.helixcraft.cpsh.mixin;

import com.helixcraft.cpsh.CrystalHUD;
import com.helixcraft.cpsh.CrystalPerSecondHUD;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class InGameHudMixin {

    @Inject(
        at = @At("TAIL"),
        method = "render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V"
    )
    private void onRender(DrawContext drawContext, RenderTickCounter tickCounter, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!client.options.hudHidden && client.player != null) {
            CrystalHUD hud = CrystalPerSecondHUD.getHUD();
            if (hud != null) {
                hud.render(drawContext, tickCounter);
            }
        }
    }
}