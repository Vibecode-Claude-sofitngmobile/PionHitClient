package dev.pionhit.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class PionHitScreen extends Screen {
    public PionHitScreen() {
        super(Component.literal("PionHitClient"));
    }

    @Override
    protected void init() {
        int center = this.width / 2;
        int top = this.height / 2 - 42;
        addRenderableWidget(Button.builder(
                Component.literal("HUD: " + (PionHitClient.isHudEnabled() ? "ON" : "OFF")),
                button -> {
                    PionHitClient.setHudEnabled(!PionHitClient.isHudEnabled());
                    button.setMessage(Component.literal("HUD: " + (PionHitClient.isHudEnabled() ? "ON" : "OFF")));
                }).bounds(center - 100, top, 200, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Aim Trainer — planned"),
                button -> {}).bounds(center - 100, top + 26, 200, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Close"),
                button -> onClose()).bounds(center - 100, top + 52, 200, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(font, title, width / 2, height / 2 - 70, 0xFF66CCFF);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
