package net.pozzums.poxium.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.pozzums.poxium.particle.ModParticles;
import net.pozzums.poxium.particle.client.PoxiumHitParticleFactory;

public class PoxiumClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ParticleFactoryRegistry.getInstance().register(
                ModParticles.POXIUM_HIT,
                PoxiumHitParticleFactory::new
        );
    }
}
