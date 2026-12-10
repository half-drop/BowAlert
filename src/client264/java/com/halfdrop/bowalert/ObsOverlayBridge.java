package com.halfdrop.bowalert;

import me.zziger.obsoverlay.OBSOverlay;
import me.zziger.obsoverlay.component.OverlayComponentRegistry;
import me.zziger.obsoverlay.component.type.HUDOverlayComponent;
import net.minecraft.resources.Identifier;

/** Referenced only when the optional OBS Overlay mod is loaded. */
final class ObsOverlayBridge {
    private static HUDOverlayComponent warning;

    private ObsOverlayBridge() { }

    static void register(Identifier id) {
        if (warning != null) return;
        // Keep the old behaviour until opted in; do not change how menus affect the HUD.
        HUDOverlayComponent component = new HUDOverlayComponent(id, false, false);
        OverlayComponentRegistry.registerComponent(component);
        warning = component;
    }

    static void draw(Runnable render) {
        // A failed or inactive backend returns a no-op API. Do not cache it.
        var api = OBSOverlay.getAPI();
        api.beginDraw(warning);
        try {
            render.run();
        } finally {
            api.endDraw(warning);
        }
    }
}
