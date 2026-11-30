package com.farm.client.gui.screens;

import com.farm.networking.ConnectFarmerDroneToServerServerBoundPayload;
import com.farm.entity.FarmerDrone;
import com.farm.networking.DisconnectFarmerDroneFromServerServerBoundPayload;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class FarmerDroneConfigScreen extends Screen {
    private final FarmerDrone farmerDrone;
    private EditBox serverAddress;
    private Button connectButton;
    private Button disconnectButton;
    private Button closeButton;

    public FarmerDroneConfigScreen(FarmerDrone farmerDrone) {
        super(Component.literal("Farmer Drone Config"));
        this.farmerDrone = farmerDrone;
    }

    @Override
    protected void init() {
        closeButton = Button.builder(Component.literal("X"), button -> onClose())
                .bounds(this.width - 30, 10, 20, 20).build();
        serverAddress = new EditBox(this.font, this.width / 4, this.height / 2, this.width / 2, 24, Component.literal("Server Address"));
        disconnectButton = Button.builder(Component.literal("Disconnect"), button -> onDisconnect())
                .bounds(this.width / 2 - 110, this.height / 2 + 40, 100, 20).build();
        connectButton = Button.builder(Component.literal("Connect"), button -> onConnect())
                .bounds(this.width / 2 + 10, this.height / 2 + 40, 100, 20).build();
        serverAddress.setValue(farmerDrone.getServerAddress());
        this.addRenderableWidget(serverAddress);
        this.addRenderableWidget(disconnectButton);
        this.addRenderableWidget(connectButton);
    }

    public void onConnect() {
        ClientPlayNetworking.send(new ConnectFarmerDroneToServerServerBoundPayload(this.serverAddress.getValue(), this.farmerDrone.getUUID().toString()));
    }

    public void onDisconnect() {
        ClientPlayNetworking.send(new DisconnectFarmerDroneFromServerServerBoundPayload(this.farmerDrone.getUUID().toString()));
    }
}
