package org.polyfrost.betterscreens.config;

import org.polyfrost.oneconfig.api.config.v1.Config;
import org.polyfrost.oneconfig.api.config.v1.annotations.Dropdown;
import org.polyfrost.oneconfig.api.config.v1.annotations.Slider;
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch;

public class BetterScreensConfig extends Config {
    public BetterScreensConfig() {
        super(org.polyfrost.betterscreens.BetterScreens.ID + ".json", org.polyfrost.betterscreens.BetterScreens.NAME, Category.QOL);

        loadFrom("patcher.toml");
    }

    // 1.8 (and maybe 1.16 if you really care) only
    @Switch(
        title = "betterscreens.config.inventory_position",
        description = "betterscreens.config.inventory_position.description"
    )
    public boolean inventoryPosition = true;

    // all
    @Switch(
        title = "betterscreens.config.prevent_closing_screens",
        description = "betterscreens.config.prevent_closing_screens.description"
    )
    public boolean preventClosingScreens = false;
    // public boolean dontResetCursor = false;

    @Switch(
        title = "betterscreens.config.click_out_of_containers",
        description = "betterscreens.config.click_out_of_containers.description"
    )
    public boolean clickOutOfContainers = false;

    @Dropdown(
        title = "betterscreens.config.inventory_scale",
        description = "betterscreens.config.inventory_scale.description",
        options = {"betterscreens.config.inventory_scale.option.off", "betterscreens.config.inventory_scale.option.1_small", "betterscreens.config.inventory_scale.option.2_normal", "betterscreens.config.inventory_scale.option.3_large", "4", "betterscreens.config.inventory_scale.option.5_auto"}
    )
    public int inventoryScale = 0;

    public int getInventoryScale() {
        return inventoryScale == 0 ? -1 : inventoryScale;
    }

    @Slider(
        title = "betterscreens.config.container_background_opacity",
        description = "betterscreens.config.container_background_opacity.description"
    )
    public float containerBackgroundOpacity = (208/255F) * 100F;

    @Slider(
        title = "betterscreens.config.container_opacity",
        description = "betterscreens.config.container_opacity.description"
    )
    public float containerOpacity = 100F;

    // modern only
    // public boolean removeRecipeBookShift = false;

}

