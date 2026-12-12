/*******************************************************************************
 * Copyright 2023, the Glitchfiend Team.
 * All rights reserved.
 ******************************************************************************/
package glitchcore.forge.handlers;

import glitchcore.event.EventManager;
import glitchcore.event.client.RegisterParticleSpritesEvent;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.core.WritableRegistry;
import net.minecraft.core.particles.ParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegisterEvent;

@Mod.EventBusSubscriber(value = Dist.CLIENT)
public class RegisterParticleProvidersEventHandler
{
    @SubscribeEvent
    public static void onRegisterParticleProviders(RegisterEvent event)
    {
        if (!event.getRegistryKey().equals(ClientRegistries.PARTICLE_PROVIDER))
            return;

        EventManager.fire(new RegisterParticleSpritesEvent((type, registration) -> {
            ParticleResources.register((WritableRegistry)event.getVanillaRegistry(), (ParticleType)type, (ParticleResources.SpriteParticleRegistration) spriteSet -> ((RegisterParticleSpritesEvent.SpriteParticleRegistration)registration).create(spriteSet));
        }));
    }
}
