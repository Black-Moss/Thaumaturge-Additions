package com.blackmoss.thaumaturgeadditions.client.gui;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.blackmoss.thaumaturgeadditions.config.ThaumaturgeAdditionsServerConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.ConfigElement;
import net.minecraftforge.fml.client.IModGuiFactory;
import net.minecraftforge.fml.client.config.GuiConfig;
import net.minecraftforge.fml.client.config.IConfigElement;

import java.util.Collections;
import java.util.List;
import java.util.Set;

public final class ThaumaturgeAdditionsGuiFactory implements IModGuiFactory {
    @Override
    public void initialize(Minecraft minecraftInstance) {
    }

    @Override
    public boolean hasConfigGui() {
        return true;
    }

    @Override
    public GuiScreen createConfigGui(GuiScreen parentScreen) {
        ConfigCategory category = ThaumaturgeAdditionsServerConfig.getConfigCategory();
        List<IConfigElement> elements = category == null
                ? Collections.emptyList()
                : new ConfigElement(category).getChildElements();
        return new GuiConfig(parentScreen, elements,
                ThaumaturgeAdditions.MODID, false, false,
                ThaumaturgeAdditions.MOD_NAME, ThaumaturgeAdditions.MOD_NAME) {
            @Override
            public void onGuiClosed() {
                super.onGuiClosed();
                ThaumaturgeAdditionsServerConfig.reload();
            }
        };
    }

    @Override
    public Set<RuntimeOptionCategoryElement> runtimeGuiCategories() {
        return Collections.emptySet();
    }
}
