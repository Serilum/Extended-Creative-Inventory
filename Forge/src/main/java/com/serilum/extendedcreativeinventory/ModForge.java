package com.serilum.extendedcreativeinventory;

import com.natamus.collective.check.RegisterMod;
import com.natamus.collective.check.ShouldLoadCheck;
import com.serilum.extendedcreativeinventory.util.Reference;
import com.serilum.extendedcreativeinventory.util.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;

@Mod(Reference.MOD_ID)
public class ModForge {

	public ModForge() {
		if (!ShouldLoadCheck.shouldLoad(Reference.MOD_ID)) {
			return;
		}

		IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
		modEventBus.addListener(this::loadComplete);

		setGlobalConstants();
		ModCommon.init();

		registerCreativeModeTab(modEventBus);

		RegisterMod.register(Reference.NAME, Reference.MOD_ID, Reference.VERSION, Reference.ACCEPTED_VERSIONS);
	}

	private void registerCreativeModeTab(IEventBus modEventBus) {
		DeferredRegister<CreativeModeTab> creativeModeTabRegister = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Reference.MOD_ID);
		creativeModeTabRegister.register("extended", ModForge::buildExtendedTab);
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
