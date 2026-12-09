package com.serilum.extendedcreativeinventory.mixin;

import com.serilum.extendedcreativeinventory.util.Util;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = CreativeModeTabs.class, priority = 1001)
public class CreativeModeTabsMixin {
	@Inject(method = "buildAllTabContents(Lnet/minecraft/world/item/CreativeModeTab$ItemDisplayParameters;)V", at = @At(value = "RETURN"))
	private static void buildAllTabContents(CreativeModeTab.ItemDisplayParameters parameters, CallbackInfo ci) {
		Util.rebuildExtendedTabAfterOtherTabs(parameters);
	}
}
