package com.example.nonetherportal.mixin;

import com.example.nonetherportal.NoNetherPortalConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.NetherPortalBlock;
import net.minecraft.world.level.block.Portal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityMixin {
	/**
	 * Called when an entity stands inside a portal block. If we cancel here, the portal
	 * countdown never starts: no nausea overlay and no teleport. Only affects players
	 * and only Nether portals (End portals/gateways keep working).
	 */
	@Inject(method = "setAsInsidePortal", at = @At("HEAD"), cancellable = true)
	private void nonetherportal$blockNetherPortal(Portal portal, BlockPos pos, CallbackInfo ci) {
		if (NoNetherPortalConfig.get().blockNetherPortals
				&& (Object) this instanceof Player
				&& portal instanceof NetherPortalBlock) {
			ci.cancel();
		}
	}
}
