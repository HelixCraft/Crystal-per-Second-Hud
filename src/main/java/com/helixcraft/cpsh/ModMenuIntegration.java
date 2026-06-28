package com.helixcraft.cpsh;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;

public class ModMenuIntegration implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> {
            CrystalHUD hud = CrystalPerSecondHUD.getHUD();
            CrystalCounter counter = CrystalPerSecondHUD.getCounter();
            if (hud == null || counter == null) return null;
            return new HUDEditorScreen(hud, counter);
        };
    }
}
