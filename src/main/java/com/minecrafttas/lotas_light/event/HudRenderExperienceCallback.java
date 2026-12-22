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

public interface HudRenderExperienceCallback {
	public static Event<HudRenderExperienceCallback> EVENT = EventFactory.createArrayBacked(HudRenderExperienceCallback.class, 
		//# 26.4.1
//$$			(listeners) -> (matrixStack) -> {
//$$				for (HudRenderExperienceCallback listener : listeners)
//$$					listener.onRenderPre(matrixStack);
			//# def
		(listeners) -> (matrixStack, delta) -> {
		for (HudRenderExperienceCallback listener : listeners)
			listener.onRenderPre(matrixStack, delta);
		//# end
	});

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
