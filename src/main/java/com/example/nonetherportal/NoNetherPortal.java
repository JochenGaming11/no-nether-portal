package com.example.nonetherportal;

import net.fabricmc.api.ModInitializer;

public class NoNetherPortal implements ModInitializer {
	@Override
	public void onInitialize() {
		NoNetherPortalConfig.load();
	}
}
