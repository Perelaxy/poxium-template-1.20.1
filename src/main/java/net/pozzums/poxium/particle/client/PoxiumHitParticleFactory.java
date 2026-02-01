package net.pozzums.poxium.particle.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleFactory;
import net.minecraft.client.particle.SpriteProvider;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.DefaultParticleType;

@Environment(EnvType.CLIENT)
public class PoxiumHitParticleFactory
        implements ParticleFactory<DefaultParticleType> {

    private final SpriteProvider sprites;

    public PoxiumHitParticleFactory(SpriteProvider sprites) {
        this.sprites = sprites;
    }

    @Override
    public Particle createParticle(
            DefaultParticleType type,
            ClientWorld world,
            double x, double y, double z,
            double velocityX, double velocityY, double velocityZ
    ) {
        // Velocity X encodes level (hacky but reliable)
        int level = Math.max(1, (int) Math.round(Math.abs(velocityX)));

        PoxiumHitParticle particle =
                new PoxiumHitParticle(world, x, y, z,
                        world.random.nextGaussian() * 0.02,
                        world.random.nextGaussian() * 0.02,
                        world.random.nextGaussian() * 0.02,
                        level
                );

        particle.setSprite(sprites);
        return particle;
    }
}
