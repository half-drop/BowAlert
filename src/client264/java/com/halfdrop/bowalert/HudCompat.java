package com.halfdrop.bowalert;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;

final class HudCompat {
    private HudCompat() { }

    static void register() {
        HudElementRegistry.attachElementAfter(VanillaHudElements.CROSSHAIR,
                Identifier.fromNamespaceAndPath("bowalert", "warning"), BowAlertHud::render);
    }

    static void blit(GuiGraphicsExtractor graphics, Identifier texture, int x, int y, int size) {
        graphics.blit(GuiPipeline.TEXTURED, texture, x, y, 0.0F, 0.0F, size, size, size, size);
    }
}
