package com.farm.networking;

import com.farm.FarmerDrones;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NullMarked;

public record RequestDronesFromServerServerBoundPayload() implements CustomPacketPayload {
    public static final Identifier RETRIEVE_DRONES_FROM_SERVER_PAYLOAD_ID = FarmerDrones.id("retrieve_drones_from_server");
    public static final CustomPacketPayload.Type<RequestDronesFromServerServerBoundPayload> TYPE = new CustomPacketPayload.Type<>(RETRIEVE_DRONES_FROM_SERVER_PAYLOAD_ID);
    public static final StreamCodec<RegistryFriendlyByteBuf, RequestDronesFromServerServerBoundPayload> CODEC = StreamCodec.unit(
            new RequestDronesFromServerServerBoundPayload());

    @Override
    @NullMarked
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
