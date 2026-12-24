package io.github.femboyservice.uwmod;

import io.github.femboyservice.uwmod.event.endTickEvent;
import net.ornithemc.osl.lifecycle.api.client.MinecraftClientEvents;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.ornithemc.osl.entrypoints.api.ModInitializer;

public class Main implements ModInitializer {

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod name as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LogManager.getLogger("uwmod");

	@Override
	public void init() {
		LOGGER.info("Starting initialisation.");

		MinecraftClientEvents.TICK_END.register(new endTickEvent()::register);

		LOGGER.info("Initialisation finished.");
	}
}
