package com.farm.world.inventory;

import com.farm.init.ModItemTags;
import com.farm.init.ModMenuTypes;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NullMarked;

public class ServerInventoryMenu extends AbstractContainerMenu {
    private final Container container;

    public ServerInventoryMenu(int containerId, Inventory inventory) {
        this(containerId, inventory, new SimpleContainer(9));
    }

    public ServerInventoryMenu(int containerId, Inventory inventory, Container container) {
        super(ModMenuTypes.SERVER_INVENTORY, containerId);
        this.container = container;
        this.addSlot(new DiskSlot(this.container, 0, 80, 18));
        this.addStandardInventorySlots(inventory, 8, 84);
    }

    @Override
    @NullMarked
    public ItemStack quickMoveStack(Player player, int slotIndex) {
        ItemStack clicked = ItemStack.EMPTY;
        Slot slot = this.slots.get(slotIndex);
        if (slot.hasItem()) {
            ItemStack stack = slot.getItem();
            clicked = stack.copy();
            if (slotIndex < 1) {
                if (!this.moveItemStackTo(stack, 1, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (!this.moveItemStackTo(stack, 0, 1, false)) {
                return ItemStack.EMPTY;
            }

            if (stack.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }

        return clicked;
    }

    @Override
    @NullMarked
    public boolean stillValid(Player player) {
        return this.container.stillValid(player);
    }

    @Override
    @NullMarked
    public void removed(Player player) {
        super.removed(player);
        this.container.stopOpen(player);
    }

    private static class DiskSlot extends Slot {
        public DiskSlot(Container container, int slot, int x, int y) {
            super(container, slot, x, y);
        }

        public boolean mayPlace(final ItemStack itemStack) {
            return itemStack.is(ModItemTags.DISK);
        }

        public int getMaxStackSize() {
            return 1;
        }
    }
}
