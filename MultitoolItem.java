package com.example.multitool;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;

public class MultitoolItem extends Item {
    public MultitoolItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        // Shift + ПКМ: мотыга
        if (player != null && player.isShiftKeyDown()) {
            return Items.IRON_HOE.useOn(context);
        }
        // ПКМ: сначала топор (обтёсывание), потом лопата (тропинка)
        InteractionResult result = Items.IRON_AXE.useOn(context);
        if (result != InteractionResult.PASS) {
            return result;
        }
        return Items.IRON_SHOVEL.useOn(context);
    }
}
