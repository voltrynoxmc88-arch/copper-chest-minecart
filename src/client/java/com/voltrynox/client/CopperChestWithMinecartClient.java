package com.voltrynox.client;

import com.voltrynox.CopperChestWithMinecart;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.MinecartEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;

public class CopperChestWithMinecartClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {

		EntityRendererRegistry.register(
				CopperChestWithMinecart.COPPER_CHEST_MINECART,
				context -> new MinecartEntityRenderer(
						context,
						EntityModelLayers.CHEST_MINECART
				)
		);
	}
}