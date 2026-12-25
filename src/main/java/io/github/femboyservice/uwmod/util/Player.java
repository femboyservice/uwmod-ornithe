package io.github.femboyservice.uwmod.util;

import io.github.femboyservice.uwmod.customClass.BlockPos;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.living.player.LocalClientPlayerEntity;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.ScoreboardScore;
import net.minecraft.scoreboard.team.Team;
import net.minecraft.text.Formatting;
import net.minecraft.text.LiteralText;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Optional;
import java.util.Timer;
import java.util.TimerTask;

public class Player {
	//<editor-fold desc="Minecraft references">
	private static Minecraft getMinecraft() {
		return Minecraft.getInstance();
	}

	@NotNull public static Optional<LocalClientPlayerEntity> getPlayer() {
		return Optional.of(getMinecraft().player);
	}

	public static void sendMessage(String message) {
		getPlayer().ifPresent(player -> {
			player.addMessage(new LiteralText(
				Formatting.DARK_GRAY + "[" + Formatting.AQUA + Formatting.BOLD + "uwmod" + Formatting.DARK_GRAY + "] " + Formatting.RESET + message
			));
		});
	}

	public static void sendMessage(Text message) {
		getPlayer().ifPresent(player -> {
			player.addMessage(message);
		});
	}

	public static void sendTitle(String title, String sub, int fadeIn, int stay, int fadeOut) {
		getMinecraft().gui.setTitles(null, null, fadeIn, stay, fadeOut); // timings
		getMinecraft().gui.setTitles(null, sub, 0, 0, 0); // subtitle
		getMinecraft().gui.setTitles(title, null, 0, 0, 0); // title
	}

	public static void playSound(String sound, float volume, float pitch) {
		getPlayer().ifPresent(player -> {
			player.playSound(sound, volume, pitch);
		});
	}

	@Nullable public static BlockPos getCurrentPosition() {
		Optional<LocalClientPlayerEntity> optionalPlayer = getPlayer();
		if (optionalPlayer.isPresent()) {
			LocalClientPlayerEntity player = optionalPlayer.get();

			return new BlockPos(player.x, player.y, player.z);
		} else {
			return null;
		}
	}

	@Nullable public static String getScoreboardText(int wantedScore) {
		Scoreboard scoreboard = getMinecraft().world.getScoreboard();
		ScoreboardObjective objective = scoreboard.getDisplayObjective(1);
		if (objective == null) {return null;}

		for (ScoreboardScore score: scoreboard.getScores(objective)) {
			String owner = score.getOwner();
			if (owner == null || owner.startsWith("#") || score.get() != wantedScore) {continue;}

			Team team = scoreboard.getTeamOfMember(owner);
			String line = Team.getMemberDisplayName(team, owner);
			return line.replaceAll("(?i)§[0-9A-FK-OR]", "");
		}

		return null;
	}
	//</editor-fold>

	//<editor-fold desc="Global UHC">
	private static final HashMap<String, Boolean> messagesWithCoords = new HashMap<>();
	static {
		// message, isVote
		messagesWithCoords.put("Votre vote blanc ", true); // blanc
		messagesWithCoords.put("Vous portez votre vote ", true); // joueur
		messagesWithCoords.put("urnes ne sont pas ouvertes", true); // pas vote
		messagesWithCoords.put("urne est pleine", true); // pleine
		messagesWithCoords.put("avez déjà voté blanc dans cette urne", true); // vote mm urne
		messagesWithCoords.put("Votre vote est déjà comptabilisé", true); // vote urne diff
		messagesWithCoords.put("Votre Honneur vous empêche d'exprimer", true); // vote qd honneur trop bas

		messagesWithCoords.put("Vous vous recueillez auprès de votre", false); // sanctuaire
	}

	public static HashMap<String, Boolean> getMessagesWithCoords() {return messagesWithCoords;}
	//</editor-fold>

	//<editor-fold desc="LGUHC">
	public static class LGUHC {
		// vars
		private boolean sendTitle = true;
		private String roleName = "";

		private final String[] cannotAnnounceCouple = {"rival", "cupidon"};
		private boolean announceCouple = false;
		private boolean announceRole = true;

		// methods
		public void setRole(String value) {roleName = value;}
		public String getRole() {return roleName;}

		public boolean shouldSendTitle() {return sendTitle;}
		public void shouldSendTitle(boolean value) {sendTitle = value;}

		public boolean shouldAnnounceCouple() { return announceCouple; }
		public void shouldAnnounceCouple(boolean value) {announceCouple = value;}

		public boolean shouldAnnounceRole() { return announceRole; }
		public void shouldAnnounceRole(boolean value) {announceRole = value;}

		// custom methods
		public void sendMessage(String message) {
			getPlayer().ifPresent(player -> {
				player.addMessage(new LiteralText(
					Formatting.DARK_GRAY + "[" + Formatting.RED + Formatting.BOLD + "LG UHC" + Formatting.DARK_GRAY + "] " + Formatting.RESET + message
				));
			});
		}

		public boolean roleCanAnnounceCouple() {
			for (String role: cannotAnnounceCouple) {
				if (role.equals(roleName)) {
					return false;
				}
			}

			return true;
		}

		public void reset() {
			sendTitle = true;
			roleName = "";
			announceCouple = false;
			announceRole = true;
		}

		public void startCoupleTimer() {
			announceCouple = false;

			Timer timer = new Timer("CoupleCountdown", true);
			timer.scheduleAtFixedRate(new TimerTask() {
				int remaining = 5; // 5secs

				@Override
				public void run() {
					final int current = remaining;

					if (current > 0) {
						// waiting
						sendMessage(
							Formatting.BLUE + "Annonce du " +
								Formatting.LIGHT_PURPLE + "couple" +
								Formatting.BLUE + " dans " +
								Formatting.LIGHT_PURPLE + current +
								Formatting.LIGHT_PURPLE + " seconde" +
								Formatting.LIGHT_PURPLE + (current != 1 ? "s" : "") +
								Formatting.BLUE + "..."
						);
					}

					if (remaining <= 0) {
						cancel();          // stop this timer task
						timer.cancel();    // stop the timer thread
						return;
					}
					remaining--;
				}
			}, 100, 1000); // delay (in Ms), then every period (in Ms)
		}

		public void startRoleTimer() {
			announceRole = false;

			Timer timer = new Timer("ChatCountdown", true);
			timer.scheduleAtFixedRate(new TimerTask() {
				int remaining = 5; // 5secs

				@Override
				public void run() {
					final int current = remaining;

					if (current > 0) {
						// waiting
						sendMessage(
							Formatting.BLUE + "Annonces des " +
								Formatting.RED + "rôles" +
								Formatting.BLUE + " dans " +
								Formatting.RED + current +
								Formatting.RED + " seconde" +
								Formatting.RED + (current != 1 ? "s" : "") +
								Formatting.BLUE + "..."
						);
					}

					if (remaining <= 0) {
						cancel();          // stop this timer task
						timer.cancel();    // stop the timer thread
						return;
					}
					remaining--;
				}
			}, 500, 1000); // delay (in Ms), then every period (in Ms)
		}
 	}

	public static LGUHC lguhc = new LGUHC();
	public static LGUHC LGUHC() {return lguhc;}
	//</editor-fold>
}
