package com.helixcraft.cpsh.mixin;

import com.helixcraft.cpsh.CrystalCounter;
import com.helixcraft.cpsh.CrystalPerSecondHUD;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public class CrystalDestructionMixin {

    @Inject(
        at = @At("HEAD"),
        method = "attack(Lnet/minecraft/entity/Entity;)V"
    )
    private void onAttack(Entity target, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.world == null) return;

        if (target instanceof EndCrystalEntity && client.isOnThread()) {
            CrystalCounter counter = CrystalPerSecondHUD.getCounter();
            if (counter != null) {
                counter.recordCrystalDestroyed();
            }
        }
    }
}