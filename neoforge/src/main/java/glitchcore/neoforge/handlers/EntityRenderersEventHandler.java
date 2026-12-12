/*******************************************************************************
 * Copyright 2023, the Glitchfiend Team.
 * All rights reserved.
 ******************************************************************************/
package glitchcore.neoforge.handlers;

import glitchcore.core.GlitchCore;
import glitchcore.event.EventManager;
import glitchcore.event.client.RegisterColorsEvent;
import glitchcore.event.client.RegisterLayerDefinitionsEvent;
import glitchcore.event.client.RegisterRenderersEvent;
import net.minecraft.client.core.registries.ClientRegistries;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

@EventBusSubscriber(value = Dist.CLIENT)
public class EntityRenderersEventHandler
{
    @SubscribeEvent
    public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event)
    {
        EventManager.fire(new RegisterLayerDefinitionsEvent());
    }

    @SubscribeEvent
    public static void onRegisterRenderers(RegisterEvent event)
    {
        if (!event.getRegistryKey().equals(ClientRegistries.ENTITY_RENDERER))
            return;

        EventManager.fire(new RegisterRenderersEvent());
    }
}
