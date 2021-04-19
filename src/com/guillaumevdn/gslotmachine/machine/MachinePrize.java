package com.guillaumevdn.gslotmachine.machine;

import java.util.List;

import com.guillaumevdn.gcorelegacy.lib.gui.ItemData;

public class MachinePrize {

	// base
	private ItemData item;
	private List<String> commands;
	private boolean giveItem;
	private double requireMoney;

	public MachinePrize(ItemData item, List<String> commands, boolean giveItem, double requireMoney) {
		this.item = item;
		this.commands = commands;
		this.giveItem = giveItem;
		this.requireMoney = requireMoney;
	}

	// get
	public ItemData getItem() {
		return item;
	}

	public List<String> getCommands() {
		return commands;
	}

	public boolean getGiveItem() {
		return giveItem;
	}

	public double getRequireMoney() {
		return requireMoney;
	}

}
