package com.helixcraft.cpsh.mixin;

import com.helixcraft.cpsh.CrystalCounter;
import com.helixcraft.cpsh.CrystalPerSecondHUD;

//? if >=26.1 {
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
//?} else {
/*import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
*///?}

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if >=26.1 {
@Mixin(Player.class)
//?} else {
/*@Mixin(PlayerEntity.class)
*///?}
public class CrystalDestructionMixin {

    //? if >=26.1 {
    @Inject(
        at = @At("HEAD"),
        method = "attack(Lnet/minecraft/world/entity/Entity;)V"
    )
    private void onAttack(Entity target, CallbackInfo ci) {
        Minecraft client = Minecraft.getInstance();
    //?} else {
    /*@Inject(
        at = @At("HEAD"),
        method = "attack(Lnet/minecraft/entity/Entity;)V"
    )
    private void onAttack(Entity target, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
    *///?}
        if (client == null) return;
        //? if >=26.1 {
        if (client.level == null) return;
        if (target instanceof EndCrystal && client.isSameThread()) {
        //?} else {
        /*if (client.world == null) return;
        if (target instanceof EndCrystalEntity && client.isOnThread()) {
        *///?}
            CrystalCounter counter = CrystalPerSecondHUD.getCounter();
            if (counter != null) {
                counter.recordCrystalDestroyed();
            }
        }
    }
}
