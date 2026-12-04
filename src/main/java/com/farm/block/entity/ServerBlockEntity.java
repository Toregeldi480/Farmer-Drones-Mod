package com.farm.block.entity;

import com.farm.init.ModBlockEntities;
import com.farm.init.ModComponents;
import com.farm.init.ModItemTags;
import com.farm.world.inventory.ServerInventoryMenu;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.NullMarked;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ServerBlockEntity extends BaseContainerBlockEntity {
//    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);
    private NonNullList<ItemStack> items;
    private List<UUID> farmerDrones;
    private List<String> commands;

    public ServerBlockEntity(BlockPos pos, BlockState state) {
        this(ModBlockEntities.SERVER_BLOCK_ENTITY, pos, state);
    }

    public ServerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        items = NonNullList.withSize(getContainerSize(), ItemStack.EMPTY);
        farmerDrones = new ArrayList<>();
        commands = new ArrayList<>();
    }

    @Override
    @NullMarked
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);

        items = NonNullList.withSize(getContainerSize(), ItemStack.EMPTY);
        ContainerHelper.loadAllItems(input, items);

        farmerDrones = new ArrayList<>();
        ValueInput.TypedInputList<String> farmerDronesList = input.listOrEmpty("Drones", Codec.STRING);
        farmerDronesList.stream().forEach(uuid -> farmerDrones.add(UUID.fromString(uuid)));

        this.commands = new ArrayList<>();
        ValueInput.TypedInputList<String> commandsList = input.listOrEmpty("Commands", Codec.STRING);
        commandsList.stream().forEach(this.commands::add);
    }

    @Override
    @NullMarked
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);

        ContainerHelper.saveAllItems(output, this.items);

        ValueOutput.TypedOutputList<String> farmerDronesList = output.list("Drones", Codec.STRING);
        farmerDrones.forEach(uuid -> farmerDronesList.add(uuid.toString()));

        ValueOutput.TypedOutputList<String> commandsList = output.list("Commands", Codec.STRING);
        this.commands.forEach(commandsList::add);
    }

    @Override
    @NullMarked
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return this.saveWithoutMetadata(registries);
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    @NullMarked
    protected Component getDefaultName() {
        return Component.literal("Server");
    }

    @Override
    @NullMarked
    protected NonNullList<ItemStack> getItems() {
        return this.items;
    }

    @Override
    @NullMarked
    protected void setItems(NonNullList<ItemStack> items) {
        this.items = items;
    }

    @Override
    @NullMarked
    protected AbstractContainerMenu createMenu(int containerId, Inventory inventory) {
        return new ServerInventoryMenu(containerId, inventory, this);
    }

    @Override
    public int getContainerSize() {
        return 1;
    }


    public void loadDisk() {
        ItemStack itemStack = this.items.getFirst();
        if (itemStack.is(ModItemTags.DISK)) {
            commands = itemStack.get(ModComponents.DISK_SOURCE_CODE).lines().toList();
            setChanged();
        }
    }

    public int getDroneCapacity() {
        return 8;
    }

    public List<UUID> getDrones() {
        return farmerDrones;
    }

    public void addDrone(UUID uuid) {
        if (farmerDrones.contains(uuid) || getDroneCapacity() < farmerDrones.size()) return;
        farmerDrones.add(uuid);
        setChanged();
    }

    public void removeDrone(UUID uuid) {
        farmerDrones.remove(uuid);
        setChanged();
    }

    @Override
    public void setChanged() {
        super.setChanged();
        if (level != null && !level.isClientSide()) {
            BlockState state = getBlockState();
            level.sendBlockUpdated(worldPosition, state, state, Block.UPDATE_ALL);
        }
    }

    //    @Override
//    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
//
//    }
//
//    @Override
//    public AnimatableInstanceCache getAnimatableInstanceCache() {
//        return this.geoCache;
//    }
}
