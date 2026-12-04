package com.farm.client.gui.screens;

import com.farm.block.entity.ServerBlockEntity;
import com.farm.networking.LoadDiskServerBoundPayload;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ServerControlScreen extends Screen {
    private ServerBlockEntity server;
    private Button loadDiskButton;
    private List<UUID> drones = new ArrayList<>();

    public ServerControlScreen(ServerBlockEntity server) {
        super(Component.literal("Server Config"));
        this.server = server;
    }

    @Override
    protected void init() {
        drones.clear();
        drones.addAll(server.getDrones());
        loadDiskButton = Button.builder(Component.literal("Load Disk"), button -> onLoadDisk())
                .bounds(width / 2, height / 2, 100, 20).build();
        addRenderableWidget(loadDiskButton);
        for (int i = 0; i < drones.size(); i++) {
            StringWidget text = new StringWidget(Component.literal(drones.get(i).toString()), font);
            text.setPosition(0, 10 + i * 10);
            addRenderableWidget(text);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (!drones.equals(server.getDrones())) {
            rebuildWidgets();
        }
    }

    public void onLoadDisk() {
        ClientPlayNetworking.send(new LoadDiskServerBoundPayload(server.getBlockPos()));
    }
}
