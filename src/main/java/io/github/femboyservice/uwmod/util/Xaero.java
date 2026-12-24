package io.github.femboyservice.uwmod.util;

import xaero.common.XaeroMinimapSession;
import xaero.common.minimap.waypoints.Waypoint;
import xaero.common.minimap.waypoints.WaypointSet;
import xaero.common.minimap.waypoints.WaypointWorld;
import xaero.common.minimap.waypoints.WaypointsManager;
import xaero.minimap.XaeroMinimap;

import java.util.ArrayList;
import java.util.Objects;

public class Xaero {
	// vars
	private static final ArrayList<Waypoint> waypoints = new ArrayList<>();

	// enum
	public enum WaypointEnum {
		VOTE("Vote", "V", 2), SANCTUAIRE("Sanctuaire", "S", 11);

		public final String name;
		public final String key;
		public final int color;
		WaypointEnum(String name, String key, int color) {
			this.name = name;
			this.key = key;
			this.color = color;
		}
	}

	// methods
	private static double get3DDistance(double x1, double y1, double z1, double x2, double y2, double z2) {
		double dx = x2 - x1;
		double dy = y2 - y1;
		double dz = z2 - z1;

		return Math.sqrt((dx * dx) + (dy * dy) + (dz * dz));
	}

	private static boolean hasWaypointNear(int x, int y, int z) {
		for (Waypoint waypoint: waypoints) {
			// disabled
			if (waypoint.isDisabled()) {
				continue;
			}

			// get distance
			double wx = waypoint.getX(), wy = waypoint.getY(), wz = waypoint.getZ();
			double distance = get3DDistance(wx, wy, wz, x, y, z);

			if (distance <= 20) {
				return true;
			}
		}

		return false;
	}

	public static void clearWaypoints(boolean keepVote, boolean keepSanctuaire) {
		XaeroMinimapSession session = XaeroMinimapSession.getCurrentSession();
		if (session == null) {return;} // no session ?
		WaypointWorld world = session.getWaypointsManager().getCurrentWorld();
		if (world == null) {return;} // con de continuer si y'a pas de monde...

		for (Waypoint waypoint: waypoints) {
			if (Objects.equals(waypoint.getName(), WaypointEnum.VOTE.name) && keepVote) {
				continue; // keep vote waypoints
			} else if (Objects.equals(waypoint.getName(), WaypointEnum.SANCTUAIRE.name) && keepSanctuaire) {
				continue; // keep sanctuaire waypoints
			}

			// disable ingame
			waypoint.setDisabled(true);

			// create waypoint
			WaypointSet set = world.getCurrentSet();
			set.getList().remove(waypoint);
		}

		waypoints.clear();

		try {
			XaeroMinimap.instance.getSettings().saveWaypoints(world);
		} catch (Exception ignored) {}
	}

	public static void addWaypoint(int x, int y, int z, boolean isVote, int customColor) {
		WaypointEnum enumUsed = (isVote ? WaypointEnum.VOTE : WaypointEnum.SANCTUAIRE);

		// waypoint near
		if (isVote) {
			if (hasWaypointNear(x, y ,z)) {
				return;
			}
		}

		XaeroMinimapSession session = XaeroMinimapSession.getCurrentSession();
		if (session == null) {
			return;
		}

		// get xaero world
		WaypointsManager manager = session.getWaypointsManager();
		WaypointWorld world = manager.getCurrentWorld();
		if (world == null) {
			return;
		}

		// create waypoint
		WaypointSet set = world.getCurrentSet();
		Waypoint waypoint = new Waypoint(x, y, z, enumUsed.name, enumUsed.key, (customColor == 0 ? enumUsed.color : customColor));
		waypoint.setTemporary(true);
		set.getList().add(waypoint);

		// add to list
		waypoints.add(waypoint);

		// save
		try {
			XaeroMinimap.instance.getSettings().saveWaypoints(world);
		} catch (Exception ignored) {}
	}
}
