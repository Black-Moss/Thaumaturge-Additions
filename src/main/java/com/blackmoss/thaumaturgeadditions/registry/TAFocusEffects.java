package com.blackmoss.thaumaturgeadditions.registry;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.blackmoss.thaumaturgeadditions.spell.SalisMundusEffect;
import thaumcraft.api.casters.FocusEngine;

public final class TAFocusEffects {
    public static void register() {
        FocusEngine.registerElement(SalisMundusEffect.class,
                ThaumaturgeAdditions.rl("textures/foci/salis_mundus.png"),
                SalisMundusEffect.ELEMENT_COLOR);
    }
}
