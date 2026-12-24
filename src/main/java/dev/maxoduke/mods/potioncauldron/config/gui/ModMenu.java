package dev.maxoduke.mods.potioncauldron.config.gui;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.minecraft.client.gui.screens.Screen;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

@SuppressWarnings("unused")
public class ModMenu implements ModMenuApi
{
    @Override
    public @NonNull ConfigScreenFactory<@NotNull Screen> getModConfigScreenFactory()
    {
        return ConfigScreen::create;
    }
}
