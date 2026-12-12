/*******************************************************************************
 * Copyright 2023, the Glitchfiend Team.
 * All rights reserved.
 ******************************************************************************/
package glitchcore.forge.handlers;

import glitchcore.event.EventManager;
import glitchcore.event.client.RegisterLayerDefinitionsEvent;
import glitchcore.event.client.RegisterRenderersEvent;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegisterEvent;

@Mod.EventBusSubscriber(value = Dist.CLIENT)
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
