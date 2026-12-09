package com.serilum.extendedcreativeinventory.util;

import com.serilum.extendedcreativeinventory.data.Variables;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Util {
	public static CreativeModeTab buildExtendedTab(CreativeModeTab.Builder builder) {
		Variables.extendedTab = builder
			.title(Component.translatable("collective.extendedcreativeinventory.itemgroup.extended"))
			.icon(() -> new ItemStack(Items.COMMAND_BLOCK_MINECART))
			.build();

		return Variables.extendedTab;
	}

	public static List<ItemStack> getItemsWithoutTab(CreativeModeTab.ItemDisplayParameters parameters) {
		Set<Item> itemsInOtherTabs = getItemsInOtherTabs();
		List<Holder.Reference<Item>> registeredItems = parameters.holders().lookupOrThrow(Registries.ITEM).listElements().toList();
		List<ItemStack> itemsWithoutTab = new ArrayList<>();

		for (Holder.Reference<Item> registeredItem : registeredItems) {
			Item item = registeredItem.value();
			if (item.equals(Items.AIR) || itemsInOtherTabs.contains(item)) {
				continue;
			}

			itemsWithoutTab.add(new ItemStack(item));
		}

		return itemsWithoutTab;
	}

	public static Set<Item> getItemsInOtherTabs() {
		Set<Item> itemsInOtherTabs = new HashSet<>();

		for (CreativeModeTab tab : CreativeModeTabs.allTabs()) {
			if (tab.equals(Variables.extendedTab) || tab.getType().equals(CreativeModeTab.Type.SEARCH)) {
				continue;
			}

			for (ItemStack itemStack : tab.getDisplayItems()) {
				itemsInOtherTabs.add(itemStack.getItem());
			}
			for (ItemStack itemStack : tab.getSearchTabDisplayItems()) {
				itemsInOtherTabs.add(itemStack.getItem());
			}
		}

		return itemsInOtherTabs;
	}

	public static void rebuildExtendedTabAfterOtherTabs(CreativeModeTab.ItemDisplayParameters parameters) {
		if (Variables.extendedTab == null) {
			return;
		}

		Variables.extendedTab.buildContents(parameters);
		CreativeModeTabs.searchTab().buildContents(parameters);
	}
}
