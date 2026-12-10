package com.coolerpromc.productiveslimes.screen.custom;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class FilteredSlot extends Slot {
    private final int maxStackSize;

    public FilteredSlot(Container container, int slot, int x, int y, Slot.Section section, int maxStackSize) {
        super(container, slot, x, y, section);
        this.maxStackSize = maxStackSize;
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return this.container.canPlaceItem(this.getContainerSlot(), stack);
    }

    @Override
    public int getMaxStackSize() {
        return this.maxStackSize;
    }
}
