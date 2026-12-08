package dev.pionhit.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class PionHitClient implements ClientModInitializer {
    public static final String MOD_ID = "pionhitclient";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private static boolean hudEnabled = true;
    private KeyMapping openMenuKey;

    @Override
    public void onInitializeClient() {
        ModuleManager.registerDefaults();

        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath(MOD_ID, "general"));
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.pionhitclient.open_menu",
                InputConstants.Type.KEYSYM,
                InputConstants.KEY_RIGHT_SHIFT,
                category));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            ModuleManager.tick();
            while (openMenuKey.consumeClick()) {
                client.setScreen(new PionHitScreen());
            }
        });

        HudElementRegistry.attachElementBefore(
                VanillaHudElements.CHAT,
                Identifier.fromNamespaceAndPath(MOD_ID, "client_hud"),
                (graphics, deltaTracker) -> {
                    Minecraft client = Minecraft.getInstance();
                    if (!hudEnabled || client.options.hideGui || client.player == null) {
                        return;
                    }
                    graphics.fill(6, 6, 164, 28, 0x990B1020);
                    graphics.drawString(client.font,
                            Component.literal("PionHitClient | " + client.getFps() + " FPS"),
                            12, 12, 0xFF66CCFF, false);
                });

        LOGGER.info("PionHitClient initialized");
    }

    public static boolean isHudEnabled() {
        return hudEnabled;
    }

    public static void setHudEnabled(boolean enabled) {
        hudEnabled = enabled;
    }
}
