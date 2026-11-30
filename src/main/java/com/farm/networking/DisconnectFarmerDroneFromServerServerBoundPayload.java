package com.farm.networking;

import com.farm.FarmerDrones;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NullMarked;

public record DisconnectFarmerDroneFromServerServerBoundPayload(String farmerDroneUUID) implements CustomPacketPayload {
    public static final Identifier DISCONNECT_FROM_SERVER_FARMER_DRONE_PAYLOAD_ID = FarmerDrones.id("disconnect_from_server_farmer_drone");
    public static final Type<DisconnectFarmerDroneFromServerServerBoundPayload> TYPE = new Type<>(DISCONNECT_FROM_SERVER_FARMER_DRONE_PAYLOAD_ID);
    public static final StreamCodec<RegistryFriendlyByteBuf, DisconnectFarmerDroneFromServerServerBoundPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8,
            DisconnectFarmerDroneFromServerServerBoundPayload::farmerDroneUUID,
            DisconnectFarmerDroneFromServerServerBoundPayload::new
    );

    @Override
    @NullMarked
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
