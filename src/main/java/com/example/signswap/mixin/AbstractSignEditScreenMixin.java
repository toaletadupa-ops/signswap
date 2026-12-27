package com.example.signswap.mixin;

import com.example.signswap.Config;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractSignEditScreen.class)
public abstract class AbstractSignEditScreenMixin {
    @Unique private boolean signswap$swallowChar;
    @Unique private int signswap$heldKey = GLFW.GLFW_KEY_UNKNOWN;

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void signswap$onKey(int keyCode, int scanCode, int modifiers,
                                CallbackInfoReturnable<Boolean> cir) {
        signswap$swallowChar = false;
        Config config = Config.get();
        int combo = GLFW.GLFW_MOD_SHIFT | GLFW.GLFW_MOD_CONTROL
                | GLFW.GLFW_MOD_ALT | GLFW.GLFW_MOD_SUPER;
        if (!config.enabled || keyCode != config.swapKey || (modifiers & combo) != 0) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.getConnection() == null || mc.player.isSpectator()) return;

        // Przytrzymanie klawisza nie powtarza zamiany
        if (signswap$heldKey != keyCode) {
            signswap$heldKey = keyCode;
            // Ten sam pakiet, który vanilla wysyła po naciśnięciu F w grze
            mc.getConnection().send(new ServerboundPlayerActionPacket(
                    ServerboundPlayerActionPacket.Action.SWAP_ITEM_WITH_OFFHAND,
                    BlockPos.ZERO, Direction.DOWN));
        }
        signswap$swallowChar = true;
        cir.setReturnValue(true);
    }

    // Bez tego litera "f" trafiłaby na tabliczkę
    @Inject(method = "charTyped", at = @At("HEAD"), cancellable = true)
    private void signswap$onChar(char chr, int modifiers, CallbackInfoReturnable<Boolean> cir) {
        if (signswap$swallowChar) {
            signswap$swallowChar = false;
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void signswap$onTick(CallbackInfo ci) {
        if (signswap$heldKey != GLFW.GLFW_KEY_UNKNOWN && !InputConstants.isKeyDown(
                Minecraft.getInstance().getWindow().getWindow(), signswap$heldKey)) {
            signswap$heldKey = GLFW.GLFW_KEY_UNKNOWN;
        }
    }
}
