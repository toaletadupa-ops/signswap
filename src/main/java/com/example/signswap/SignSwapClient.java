package com.example.signswap;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class SignSwapClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Config.load();
        KeyMapping menu = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.signswap.menu", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_J, "category.signswap"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menu.consumeClick()) {
                if (client.screen == null) client.setScreen(new ConfigScreen());
            }
        });
    }
}
