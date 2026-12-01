package com.farm.client.gui.screens;

import com.farm.FarmerDrones;
import com.farm.block.entity.ServerBlockEntity;
import com.farm.init.ModItems;
import com.farm.networking.LoadDiskServerBoundPayload;
import com.farm.networking.SetServerAddressServerBoundPayload;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.state.MapRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.util.ColorRGBA;

import java.util.List;
import java.util.UUID;

public class ServerConfigScreen extends Screen {
    private ServerBlockEntity server;
    private List<UUID> drones;
    private EditBox addressBox;
    private Button saveButton;
    private Button loadDiskButton;
    private String address;

    public ServerConfigScreen(ServerBlockEntity server) {
        super(Component.literal("Server Config"));
        this.server = server;
        this.address = server.getAddress();
        this.drones = server.getFarmerDrones();
    }

    @Override
    protected void init() {
        addressBox = new EditBox(this.font, this.width / 2 - 150, this.height / 2, 300, 30, Component.literal("Server Address"));
        saveButton = Button.builder(Component.literal("Save"), button -> this.onDone())
                .bounds(this.width / 2 - 50, this.height / 2 + 40, 100, 20).build();
        addressBox.setValue(address);
        loadDiskButton = Button.builder(Component.literal("Load Disk"), button -> this.onLoadDisk())
                .bounds(this.width / 2 - 50, this.height / 2 + 70, 100, 20).build();
        for (int i = 0; i < this.drones.size(); i++) {
            StringWidget text = new StringWidget(Component.literal(this.drones.get(i).toString()), this.font);
            text.setPosition(0, 10 + i * 10);
            this.addRenderableWidget(text);
        }
        this.addRenderableWidget(addressBox);
        this.addRenderableWidget(saveButton);
        this.addRenderableWidget(loadDiskButton);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractRenderState(graphics, mouseX, mouseY, a);
    }

    public void onDone() {
        ClientPlayNetworking.send(new SetServerAddressServerBoundPayload(this.server.getBlockPos(), this.addressBox.getValue()));
    }

    public void onLoadDisk() {
        ClientPlayNetworking.send(new LoadDiskServerBoundPayload(this.server.getBlockPos()));
    }

    enum Tab {
        PROPERTIES
    }
}
