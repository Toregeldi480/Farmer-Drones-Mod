package com.farm.mixin;

import com.farm.block.entity.LaptopBlockEntity;
import com.farm.block.entity.ServerBlockEntity;
import com.farm.entity.FarmerDrone;
import com.farm.util.PlayerAccessor;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Player.class)
public class PlayerMixin implements PlayerAccessor {
    @Override
    public void openLaptop(LaptopBlockEntity laptop) {

    }

    @Override
    public void openServerControlScreen(ServerBlockEntity server) {

    }

    @Override
    public void openFarmerDroneConfigScreen(FarmerDrone farmerDrone) {

    }
}
