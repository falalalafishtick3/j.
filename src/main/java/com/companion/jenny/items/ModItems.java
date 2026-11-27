package com.companion.jenny.items;

import com.companion.jenny.JennyCompanion;

public final class ModItems {
    public static final GiftItem ROSE = (GiftItem) new GiftItem()
        .setRegistryName(JennyCompanion.MODID, "rose")
        .setUnlocalizedName(JennyCompanion.MODID + ".rose");

    private ModItems() {}
}
