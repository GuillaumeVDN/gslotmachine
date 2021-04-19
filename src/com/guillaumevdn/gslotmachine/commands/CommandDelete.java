package com.guillaumevdn.gslotmachine.commands;

import org.bukkit.entity.Player;

import com.guillaumevdn.gslotmachine.GSMLocale;
import com.guillaumevdn.gslotmachine.GSMPerm;
import com.guillaumevdn.gslotmachine.GSlotMachine;
import com.guillaumevdn.gslotmachine.data.Machine;
import com.guillaumevdn.gcorelegacy.GLocale;
import com.guillaumevdn.gcorelegacy.lib.command.CommandArgument;
import com.guillaumevdn.gcorelegacy.lib.command.CommandCall;
import com.guillaumevdn.gcorelegacy.lib.command.Param;
import com.guillaumevdn.gcorelegacy.lib.util.Utils;

public class CommandDelete extends CommandArgument {

	private static final Param paramMachine = new Param(Utils.asList("machine", "m"), "id", GSMPerm.GSLOTMACHINE_ADMIN, true, true);

	public CommandDelete() {
		super(GSlotMachine.inst(), Utils.asList("delete", "del", "remove", "rem"), "delete a machine", GSMPerm.GSLOTMACHINE_ADMIN, true, paramMachine);
	}

	@Override
	public void perform(CommandCall call) {
		Player sender = call.getSenderAsPlayer();
		String id = paramMachine.getStringAlphanumeric(call);
		if (id != null) {
			// not taken
			Machine machine = GSlotMachine.inst().getData().getMachines().getElement(id);
			if (machine == null) {
				GLocale.MSG_GENERIC_IDUNKNOWN.send(sender, "{plugin}", GSlotMachine.inst().getName(), "{name}", id);
				return;
			}
			// delete
			GSlotMachine.inst().getData().getMachines().delete(machine);
			GSMLocale.MSG_GSLOTMACHINE_DELETE.send(sender, "{id}", id);
		}
	}

}
