package com.farm.networking;

import com.farm.FarmerDrones;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NullMarked;

public record StartServerExecutionServerBoundPayload(BlockPos blockPos) implements CustomPacketPayload {
    public static final Identifier START_SERVER_EXECUTION_PAYLOAD_ID = FarmerDrones.id("start_server_execution");
    public static final CustomPacketPayload.Type<StartServerExecutionServerBoundPayload> TYPE = new CustomPacketPayload.Type<>(START_SERVER_EXECUTION_PAYLOAD_ID);
    public static final StreamCodec<RegistryFriendlyByteBuf, StartServerExecutionServerBoundPayload> CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC,
            StartServerExecutionServerBoundPayload::blockPos,
            StartServerExecutionServerBoundPayload::new
    );

    @Override
    @NullMarked
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
