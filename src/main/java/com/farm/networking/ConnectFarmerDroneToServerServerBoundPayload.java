package com.farm.networking;

import com.farm.FarmerDrones;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NullMarked;

public record ConnectFarmerDroneToServerServerBoundPayload(String serverAddress, String farmerDroneUUID) implements CustomPacketPayload {
    public static final Identifier CONNECT_TO_SERVER_FARMER_DRONE_PAYLOAD_ID = FarmerDrones.id("connect_to_server_farmer_drone");
    public static final CustomPacketPayload.Type<ConnectFarmerDroneToServerServerBoundPayload> TYPE = new CustomPacketPayload.Type<>(CONNECT_TO_SERVER_FARMER_DRONE_PAYLOAD_ID);
    public static final StreamCodec<RegistryFriendlyByteBuf, ConnectFarmerDroneToServerServerBoundPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8,
            ConnectFarmerDroneToServerServerBoundPayload::serverAddress,
            ByteBufCodecs.STRING_UTF8,
            ConnectFarmerDroneToServerServerBoundPayload::farmerDroneUUID,
            ConnectFarmerDroneToServerServerBoundPayload::new
    );

    @Override
    @NullMarked
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
