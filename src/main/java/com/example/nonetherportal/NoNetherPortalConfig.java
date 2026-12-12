package com.example.nonetherportal;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

/** Tiny JSON config: config/nonetherportal.json */
public final class NoNetherPortalConfig {
	private static final Logger LOGGER = LoggerFactory.getLogger("nonetherportal");
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("nonetherportal.json");

	private static NoNetherPortalConfig instance = new NoNetherPortalConfig();

	/** true = Nether portals do nothing for players. */
	public boolean blockNetherPortals = true;

	public static NoNetherPortalConfig get() {
		return instance;
	}

	public static void load() {
		if (Files.exists(FILE)) {
			try (Reader reader = Files.newBufferedReader(FILE)) {
				NoNetherPortalConfig loaded = GSON.fromJson(reader, NoNetherPortalConfig.class);
				if (loaded != null) {
					instance = loaded;
				}
			} catch (Exception e) {
				LOGGER.warn("Could not read config, using defaults", e);
			}
		} else {
			save();
		}
	}

	public static void save() {
		try (Writer writer = Files.newBufferedWriter(FILE)) {
			GSON.toJson(instance, writer);
		} catch (IOException e) {
			LOGGER.warn("Could not save config", e);
		}
	}
}
