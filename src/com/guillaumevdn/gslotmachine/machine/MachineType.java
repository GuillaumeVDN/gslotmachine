package com.guillaumevdn.gslotmachine.machine;

import java.util.List;

import com.guillaumevdn.gcorelegacy.lib.versioncompat.sound.Sound;

public class MachineType {

	private String id;
	private double cost;
	private Sound animationSound, winSound, loseSound;
	private boolean refundOnDisconnect;
	private List<MachinePrize> prizes;

	public MachineType(String id, double cost, Sound animationSound, Sound winSound, Sound loseSound, boolean refundOnDisconnect, List<MachinePrize> prizes) {
		this.id = id;
		this.cost = cost;
		this.animationSound = animationSound;
		this.winSound = winSound;
		this.loseSound = loseSound;
		this.refundOnDisconnect = refundOnDisconnect;
		this.prizes = prizes;
	}

	// -----

	public String getId() {
		return id;
	}

	@Override
	public String toString() {
		return getId();
	}

	public double getCost() {
		return cost;
	}

	public Sound getAnimationSound() {
		return animationSound;
	}

	public Sound getWinSound() {
		return winSound;
	}

	public Sound getLoseSound() {
		return loseSound;
	}

	public boolean getRefundOnDisconnect() {
		return refundOnDisconnect;
	}

	public List<MachinePrize> getPrizes() {
		return prizes;
	}

}
