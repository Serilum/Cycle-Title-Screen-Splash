package com.serilum.cycletitlescreensplash.mixin;

import net.minecraft.client.gui.components.SplashRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = SplashRenderer.class, priority = 1001)
public interface SplashRendererAccessor {
	@Accessor String getSplash();
}
