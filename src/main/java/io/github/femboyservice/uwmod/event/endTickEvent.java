package io.github.femboyservice.uwmod.event;

import io.github.femboyservice.uwmod.util.Player;
import net.minecraft.client.Minecraft;

public class endTickEvent {
	private int tick = 0;

	public void register(Minecraft minecraft) {
		if (minecraft.player != null && minecraft.world != null) {
			tick++;
			if (tick != 10) { return; }
			tick = 0;

			String text = Player.getScoreboardText(9);
			if (text != null) {
				// announce couple
				if (Player.LGUHC().shouldAnnounceCouple() && text.contains(": 24m55s")) {
					Player.LGUHC().startCoupleTimer();
					return;
				}

				// announce role
				if (Player.LGUHC().getRole().isEmpty() && Player.LGUHC().shouldAnnounceRole() && text.contains(": 19m55s")) {
					Player.LGUHC().startRoleTimer();
					return;
				}
			}
		}
	}
}
