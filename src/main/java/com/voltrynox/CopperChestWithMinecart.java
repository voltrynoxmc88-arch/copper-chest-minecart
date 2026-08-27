package com.voltrynox;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.fabricmc.api.ModInitializer;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.vehicle.StorageMinecartEntity;
import net.minecraft.item.Item;
import net.minecraft.item.MinecartItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CopperChestWithMinecart implements ModInitializer {
	public static final String MOD_ID = "copper-chest-with-minecart";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final EntityType<CopperChestMinecartEntity> COPPER_CHEST_MINECART = Registry.register(
			Registries.ENTITY_TYPE,
			id("copper_chest_minecart"),
			EntityType.Builder.create(CopperChestMinecartEntity::new, SpawnGroup.MISC)
					.dimensions(0.98F, 0.7F)
					.build(RegistryKey.of(
							RegistryKeys.ENTITY_TYPE,
							id("copper_chest_minecart")
					))
	);

	public static final Item COPPER_CHEST_MINECART_ITEM = Registry.register(
			Registries.ITEM,
			id("copper_chest_minecart"),
			new MinecartItem(
					COPPER_CHEST_MINECART,
					new Item.Settings()
							.maxCount(1)
							.registryKey(
									RegistryKey.of(
											RegistryKeys.ITEM,
											id("copper_chest_minecart")
									)
							)
			)
	);

	@Override
	public void onInitialize() {
		LOGGER.info("Copper Chest Minecart loaded!");

		ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
			entries.add(COPPER_CHEST_MINECART_ITEM);
		});
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}