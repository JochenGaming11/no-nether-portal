package com.example.nonetherportal.client;

import com.example.nonetherportal.NoNetherPortalConfig;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

/** Simple settings screen opened from Mod Menu. */
public class NoNetherPortalScreen extends Screen {
	private final Screen parent;
	private Button toggleButton;

	public NoNetherPortalScreen(Screen parent) {
		super(Component.translatable("nonetherportal.config.title"));
		this.parent = parent;
	}

	@Override
	protected void init() {
		int centerX = this.width / 2;

		// Centre the title by sizing the widget to the text instead of using alignCenter().
		int titleWidth = this.font.width(this.title);
		StringWidget titleWidget = new StringWidget(centerX - titleWidth / 2, 30, titleWidth, 20, this.title, this.font);
		this.addRenderableWidget(titleWidget);

		this.toggleButton = Button.builder(toggleText(), button -> {
			NoNetherPortalConfig cfg = NoNetherPortalConfig.get();
			cfg.blockNetherPortals = !cfg.blockNetherPortals;
			NoNetherPortalConfig.save();
			button.setMessage(toggleText());
		}).bounds(centerX - 100, this.height / 2 - 10, 200, 20).build();
		this.addRenderableWidget(this.toggleButton);

		this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> this.onClose())
				.bounds(centerX - 100, this.height - 40, 200, 20).build());
	}

	private static Component toggleText() {
		boolean on = NoNetherPortalConfig.get().blockNetherPortals;
		return Component.translatable("nonetherportal.config.block",
				on ? CommonComponents.OPTION_ON : CommonComponents.OPTION_OFF);
	}

	@Override
	public void onClose() {
		NoNetherPortalConfig.save();
		// 26.3: Minecraft.setScreen() was removed; screens are set through the Gui.
		this.minecraft.gui.setScreen(this.parent);
	}
}
