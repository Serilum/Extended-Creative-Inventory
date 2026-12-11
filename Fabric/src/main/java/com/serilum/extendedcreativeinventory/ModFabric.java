package com.serilum.extendedcreativeinventory;

import com.serilum.collective.check.RegisterMod;
import com.serilum.collective.check.ShouldLoadCheck;
import com.serilum.extendedcreativeinventory.util.Reference;
import com.serilum.extendedcreativeinventory.util.Util;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;

public class ModFabric implements ModInitializer {

	@Override
	public void onInitialize() {
		if (!ShouldLoadCheck.shouldLoad(Reference.MOD_ID)) {
			return;
		}

		setGlobalConstants();
		ModCommon.init();

		registerCreativeModeTab();
		loadEvents();

		RegisterMod.register(Reference.NAME, Reference.MOD_ID, Reference.VERSION, Reference.ACCEPTED_VERSIONS);
	}

	private void registerCreativeModeTab() {
		CreativeModeTab.Builder builder = FabricCreativeModeTab.builder().displayItems((parameters, output) -> output.acceptAll(Util.getItemsWithoutTab(parameters)));
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(Reference.MOD_ID, "extended"), Util.buildExtendedTab(builder));
	}

	private void loadEvents() {

	}

	private static void setGlobalConstants() {

	}
}
