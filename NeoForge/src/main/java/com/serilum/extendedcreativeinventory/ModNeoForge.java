package com.serilum.extendedcreativeinventory;

import com.natamus.collective.check.RegisterMod;
import com.natamus.collective.check.ShouldLoadCheck;
import com.serilum.extendedcreativeinventory.util.Reference;
import com.serilum.extendedcreativeinventory.util.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(Reference.MOD_ID)
public class ModNeoForge {

	public ModNeoForge(IEventBus modEventBus) {
		if (!ShouldLoadCheck.shouldLoad(Reference.MOD_ID)) {
			return;
		}

		modEventBus.addListener(this::loadComplete);

		setGlobalConstants();
		ModCommon.init();

		registerCreativeModeTab(modEventBus);

		RegisterMod.register(Reference.NAME, Reference.MOD_ID, Reference.VERSION, Reference.ACCEPTED_VERSIONS);
	}

	private void registerCreativeModeTab(IEventBus modEventBus) {
		DeferredRegister<CreativeModeTab> creativeModeTabRegister = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Reference.MOD_ID);
		creativeModeTabRegister.register("extended", ModNeoForge::buildExtendedTab);
		creativeModeTabRegister.register(modEventBus);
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
