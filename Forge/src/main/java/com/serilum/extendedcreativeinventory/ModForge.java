package com.serilum.extendedcreativeinventory;

import com.serilum.collective.check.RegisterMod;
import com.serilum.collective.check.ShouldLoadCheck;
import com.serilum.extendedcreativeinventory.util.Reference;
import com.serilum.extendedcreativeinventory.util.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;

@Mod(Reference.MOD_ID)
public class ModForge {

	public ModForge(FMLJavaModLoadingContext modLoadingContext) {
		if (!ShouldLoadCheck.shouldLoad(Reference.MOD_ID)) {
			return;
		}

		BusGroup busGroup = modLoadingContext.getModBusGroup();
		FMLLoadCompleteEvent.getBus(busGroup).addListener(this::loadComplete);

		setGlobalConstants();
		ModCommon.init();

		registerCreativeModeTab(busGroup);

		RegisterMod.register(Reference.NAME, Reference.MOD_ID, Reference.VERSION, Reference.ACCEPTED_VERSIONS);
	}

	private void registerCreativeModeTab(BusGroup busGroup) {
		DeferredRegister<CreativeModeTab> creativeModeTabRegister = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Reference.MOD_ID);
		creativeModeTabRegister.register("extended", ModForge::buildExtendedTab);
		creativeModeTabRegister.register(busGroup);
	}

	private static CreativeModeTab buildExtendedTab() {
		CreativeModeTab.Builder builder = CreativeModeTab.builder().displayItems((parameters, output) -> output.acceptAll(Util.getItemsWithoutTab(parameters)));
		return Util.buildExtendedTab(builder);
	}

	private void loadComplete(final FMLLoadCompleteEvent event) {

	}

	private static void setGlobalConstants() {

	}
}
