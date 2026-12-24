package io.github.femboyservice.uwmod.mixin;

import io.github.femboyservice.uwmod.customClass.BlockPos;
import io.github.femboyservice.uwmod.util.Player;
import io.github.femboyservice.uwmod.util.Roles;
import io.github.femboyservice.uwmod.util.Xaero;
import net.minecraft.client.network.handler.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.ChatMessageS2CPacket;
import net.minecraft.text.Formatting;
import net.minecraft.text.LiteralText;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.text.Normalizer;
import java.util.Timer;
import java.util.TimerTask;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class handleChatMessage {
	@Inject(
		method = "handleChatMessage",
		at = @At("HEAD"),
		cancellable = true
	)
	private void onChat(ChatMessageS2CPacket packet, CallbackInfo callbackInfo) {
		if (packet.getType() == 2) { return; } // 0 = chat, 1 = server, 2 = action bar
		String message = packet.getMessage().getString().replaceAll("§.", ""); // no color codes

		//<editor-fold desc="List check">
		// coords
		for (String string: Player.getMessagesWithCoords().keySet()) {
			if (message.contains(string)) {
				// get current pos
				BlockPos blockPos = Player.getCurrentPosition();
				if (blockPos == null) {
					callbackInfo.cancel();
					return;
				}

				// handle logic
				boolean isVote = Player.getMessagesWithCoords().get(string);
				int colorUsed = Xaero.WaypointEnum.VOTE.color;

				if (!isVote) {
					for (Text sibling: packet.getMessage().getSiblings()) {
						Formatting color = sibling.getStyle().getColor();
						boolean hasSanctuaireColor =
							color == Formatting.RED ||
								color == Formatting.YELLOW ||
								color == Formatting.GREEN ||
								color == Formatting.BLUE;

						if (sibling.getString().contains("sanctuaire") && hasSanctuaireColor) {
							colorUsed = color.getId();
							break;
						}
					}
				}

				Xaero.addWaypoint(blockPos.getBlockX(), blockPos.getBlockY(), blockPos.getBlockZ(), isVote, colorUsed);
				Player.sendMessage(packet.getMessage().append(
					new LiteralText(Formatting.DARK_GRAY + " [" +
						String.format("%.1f", blockPos.getX()) +
						" " +
						String.format("%.1f", blockPos.getY()) +
						" " +
						String.format("%.1f", blockPos.getZ()) +
						"]")
					)
				);
				callbackInfo.cancel();
				return;
			}
		}

		//</editor-fold>

		Player.LGUHC lguhc = Player.LGUHC();

		if (message.contains("Un vote est lancé ! (Vote #3)")) { // last vote -> clear vote waypoints after 10 mns
			Timer timer = new Timer();
			TimerTask timerTask = new TimerTask() {
				@Override
				public void run() {
					Xaero.clearWaypoints(false, true);
				}
			};

			timer.schedule(timerTask, 10 * 60 * 1000);
		} else if (message.contains(" • Vous êtes ")) {
			String role = Normalizer.normalize(message.substring((" • Vous êtes ").length()), Normalizer.Form.NFD).toLowerCase()
				.replaceAll("\\p{M}|['()]", "") // merci lIAm pour le regex
				.replaceAll("[ -]", "_")
				.replace("_vole", "")
				.replace("_infecte", "");  // Vu qu'on applique le .replaceAll pour les "_" avant, on peux dégagé les suffixes sans utilisé .endsWith(), c'est terriblement bien

			lguhc.setRole(role);

		} else if (message.contains(" • Objectif :")) {
			if (!lguhc.shouldSendTitle()) {return;}
			lguhc.shouldSendTitle(false);

			// solitaire
			if (message.contains("Seul")) {
				// change if trublion
				if (lguhc.getRole().equals("trublion")) {
					lguhc.setRole("trublion_solitaire");
				}
			}

			// couple announcement
			if (lguhc.roleCanAnnounceCouple()) {
				lguhc.shouldAnnounceCouple(true);
			}

			// do stuff
			Roles.getRole(lguhc.getRole()).ifPresent(role -> {
				Player.playSound("minecraft:mob.enderdragon.growl", 0.5f, 1.f);
				Player.sendTitle(
					Formatting.DARK_GRAY + "» " + Formatting.WHITE + "Vous êtes " + role.getColor() + role.getFormattedName() + Formatting.DARK_GRAY + " «",
					role.getDescription(),

					5, 50, 3
				);
			});

		} else if ((message.contains("[UHC] Les scénarios activés sont") && message.contains("Loup-Garou UHC"))) {
			Xaero.clearWaypoints(true, true);
			lguhc.reset();
		}
	}
}
