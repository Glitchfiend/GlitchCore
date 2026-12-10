/*******************************************************************************
 * Copyright 2023, the Glitchfiend Team.
 * All rights reserved.
 ******************************************************************************/
package glitchcore.neoforge.handlers;

import glitchcore.event.EventManager;
import glitchcore.event.client.RegisterParticleSpritesEvent;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;

@EventBusSubscriber(value = Dist.CLIENT)
public class RegisterParticleProvidersEventHandler
{
    @SubscribeEvent
    public static void onRegisterParticleProviders(RegisterEvent event)
    {
        if (!event.getRegistryKey().equals(ClientRegistries.PARTICLE_PROVIDER))
            return;

        EventManager.fire(new RegisterParticleSpritesEvent((type, registration) -> {
            ParticleType<?> particleType = (ParticleType<?>)type;
            Identifier id = BuiltInRegistries.PARTICLE_TYPE.getKey(particleType);
            if (id != null)
            {
                event.register(ClientRegistries.PARTICLE_PROVIDER, id, () -> ParticleResources.instantiateSpriteParticleRegistration((ParticleType)particleType, spriteSet -> ((RegisterParticleSpritesEvent.SpriteParticleRegistration)registration).create(spriteSet)));
            }
        }));
    }
}
