package com.voltrynox;

import net.minecraft.block.CopperChestBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ChestBlock;
import net.minecraft.util.math.Direction;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.vehicle.StorageMinecartEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.world.World;

public class CopperChestMinecartEntity extends StorageMinecartEntity {

    public CopperChestMinecartEntity(
            EntityType<? extends CopperChestMinecartEntity> entityType,
            World world) {
        super(entityType, world);
    }

    @Override
    protected ScreenHandler getScreenHandler(int syncId, PlayerInventory playerInventory) {
        return GenericContainerScreenHandler.createGeneric9x3(
                syncId,
                playerInventory,
                this
        );
    }

    @Override
    public ItemStack getPickBlockStack() {
        return new ItemStack(CopperChestWithMinecart.COPPER_CHEST_MINECART_ITEM);
    }

    @Override
    protected Item asItem() {
        return CopperChestWithMinecart.COPPER_CHEST_MINECART_ITEM;
    }

    @Override
    public int size() {
        return 27;
    }
    @Override
    public BlockState getDefaultContainedBlock() {
        return Blocks.COPPER_CHEST.getDefaultState()
                .with(ChestBlock.FACING, Direction.NORTH);
    }
}