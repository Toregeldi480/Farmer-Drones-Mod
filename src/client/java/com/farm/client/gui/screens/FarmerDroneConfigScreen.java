package com.farm.client.gui.screens;

import com.farm.networking.ConnectFarmerDroneToServerServerBoundPayload;
import com.farm.entity.FarmerDrone;
import com.farm.networking.DisconnectFarmerDroneFromServerServerBoundPayload;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;

public class FarmerDroneConfigScreen extends Screen {
    private final FarmerDrone farmerDrone;
    private EditBox blockPosX;
    private EditBox blockPosY;
    private EditBox blockPosZ;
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
                .bounds(width - 30, 10, 20, 20).build();
        blockPosX = new EditBox(font, width / 2 - 53, height / 2, 32, 24, Component.literal("X:"));
        blockPosY = new EditBox(font, width / 2 - 16, height / 2, 32, 24, Component.literal("Y:"));
        blockPosZ = new EditBox(font, width / 2 + 21, height / 2, 32, 24, Component.literal("Z:"));
        disconnectButton = Button.builder(Component.literal("Disconnect"), button -> onDisconnect())
                .bounds(width / 2 - 110, height / 2 + 40, 100, 20).build();
        connectButton = Button.builder(Component.literal("Connect"), button -> onConnect())
                .bounds(width / 2 + 10, height / 2 + 40, 100, 20).build();
        addRenderableWidget(blockPosX);
        addRenderableWidget(blockPosY);
        addRenderableWidget(blockPosZ);
        addRenderableWidget(disconnectButton);
        addRenderableWidget(connectButton);
    }

    public void onConnect() {
        try {
            BlockPos blockPos = new BlockPos(Integer.valueOf(blockPosX.getValue()), Integer.valueOf(blockPosY.getValue()), Integer.valueOf(blockPosZ.getValue()));
            ClientPlayNetworking.send(new ConnectFarmerDroneToServerServerBoundPayload(blockPos, farmerDrone.getUUID().toString()));
        } catch (NumberFormatException e) {
            return;
        }
    }

    public void onDisconnect() {
        ClientPlayNetworking.send(new DisconnectFarmerDroneFromServerServerBoundPayload(farmerDrone.getUUID().toString()));
    }
}
