package com.minecrafttas.lotas_light.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
//# 26.4.1
//# 1.21.1
//$$import net.minecraft.client.DeltaTracker;
//# end
//# 26.1.2
//$$import net.minecraft.client.gui.GuiGraphicsExtractor;
//# def
import net.minecraft.client.gui.GuiGraphics;
//# end

public interface HudRenderEffectsCallback {
	public static Event<HudRenderEffectsCallback> EVENT = EventFactory.createArrayBacked(HudRenderEffectsCallback.class, (listeners) ->
	//# 26.4.1
//$$	(matrixStack) -> {
//$$		for (HudRenderEffectsCallback listener : listeners)
//$$			listener.onRenderPre(matrixStack);
//$$	});
	//# def
	(matrixStack, delta) -> {
		for (HudRenderEffectsCallback listener : listeners)
			listener.onRenderPre(matrixStack, delta);
	});
	//# end

	public void onRenderPre(
			//# 26.4.1
//$$			GuiGraphicsExtractor drawContext
			//# 26.1.2
//$$			GuiGraphicsExtractor drawContext,
			//# def
			GuiGraphics drawContext,
			//# end
			//# 26.4.1
			//# 1.21.1
//$$			DeltaTracker tickCounter
			//# def
			float tickCounter
			//# end
			);
}
