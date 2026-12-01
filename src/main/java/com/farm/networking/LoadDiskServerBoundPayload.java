package com.farm.networking;

import com.farm.FarmerDrones;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import org.jspecify.annotations.NullMarked;

public record LoadDiskServerBoundPayload(BlockPos blockPos) implements CustomPacketPayload {
    public static final Identifier CLOSE_LAPTOP_DISK_MENU_PAYLOAD_ID = FarmerDrones.id("load_disk");
    public static final Type<LoadDiskServerBoundPayload> TYPE = new Type<>(CLOSE_LAPTOP_DISK_MENU_PAYLOAD_ID);
    public static final StreamCodec<RegistryFriendlyByteBuf, LoadDiskServerBoundPayload> CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC,
            LoadDiskServerBoundPayload::blockPos,
            LoadDiskServerBoundPayload::new
    );

    @Override
    @NullMarked
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
