package com.halfdrop.bowalert;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.LoggerFactory;

final class HudCompat {
    private static final Identifier WARNING = Identifier.fromNamespaceAndPath("bowalert", "warning");
    private static boolean overlayAvailable;

    private HudCompat() { }

    static void register() {
        HudElementRegistry.attachElementAfter(VanillaHudElements.CROSSHAIR,
                WARNING, BowAlertHud::render);
        if (FabricLoader.getInstance().isModLoaded("obs_overlay")) {
            // Wait until both mods have initialized, including OBS Overlay's config.
            ClientLifecycleEvents.CLIENT_STARTED.register(ignored -> {
                try {
                    ObsOverlayBridge.register(WARNING);
                    overlayAvailable = true;
                } catch (LinkageError exception) {
                    LoggerFactory.getLogger("bowalert").warn("Incompatible OBS Overlay API; BowAlert warnings will render normally.", exception);
                }
            });
        }
    }

    static void drawWarning(Runnable render) {
        if (overlayAvailable) ObsOverlayBridge.draw(render);
        else render.run();
    }

    static void blit(GuiGraphicsExtractor graphics, Identifier texture, int x, int y, int size) {
        graphics.blit(GuiPipeline.TEXTURED, texture, x, y, 0.0F, 0.0F, size, size, size, size);
    }
}
