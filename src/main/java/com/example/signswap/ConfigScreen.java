package com.example.signswap;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public class ConfigScreen extends Screen {
    private boolean waitingForKey;

    public ConfigScreen() {
        super(Component.translatable("signswap.title"));
    }

    @Override
    protected void init() {
        Config config = Config.get();
        addRenderableWidget(Button.builder(
                Component.translatable(config.enabled ? "signswap.disable" : "signswap.enable"),
                button -> {
                    config.enabled = !config.enabled;
                    Config.save();
                    rebuildWidgets();
                }).bounds(width / 2 - 100, height / 2 - 10, 200, 20).build());

        Component keyName = InputConstants.getKey(config.swapKey, 0).getDisplayName();
        Component label = waitingForKey
                ? Component.translatable("signswap.press")
                : Component.translatable("signswap.key", keyName);
        addRenderableWidget(Button.builder(label, button -> {
            waitingForKey = true;
            rebuildWidgets();
        }).bounds(width / 2 - 100, height / 2 + 16, 200, 20).build());
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (!waitingForKey) return super.keyPressed(keyCode, scanCode, modifiers);
        if (keyCode != GLFW.GLFW_KEY_ESCAPE && keyCode != GLFW.GLFW_KEY_UNKNOWN) {
            Config.get().swapKey = keyCode;
            Config.save();
        }
        waitingForKey = false;
        rebuildWidgets();
        return true;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        super.render(graphics, mouseX, mouseY, delta);
        boolean on = Config.get().enabled;
        graphics.drawCenteredString(font, title, width / 2, height / 2 - 50, 0xFFFFFF);
        graphics.drawCenteredString(font,
                Component.translatable(on ? "signswap.on" : "signswap.off"),
                width / 2, height / 2 - 30, on ? 0x55FF55 : 0xFF5555);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
