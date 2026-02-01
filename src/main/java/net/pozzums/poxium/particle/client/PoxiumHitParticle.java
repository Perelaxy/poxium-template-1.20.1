package net.pozzums.poxium.particle.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.particle.ParticleTextureSheet;
import net.minecraft.client.particle.SpriteBillboardParticle;
import net.minecraft.client.world.ClientWorld;

@Environment(EnvType.CLIENT)
public class PoxiumHitParticle extends SpriteBillboardParticle {

    protected PoxiumHitParticle(
            ClientWorld world,
            double x, double y, double z,
            double velocityX, double velocityY, double velocityZ,
            int level
    ) {
        super(world, x, y, z, velocityX, velocityY, velocityZ);

        this.scale = 0.25f + (level * 0.06f);
        this.maxAge = 10 + level;

        this.velocityMultiplier = 0.85f;
        this.gravityStrength = 0.08f;

        // Purple sickly tint
        this.red   = 0.65f;
        this.green = 0.1f;
        this.blue  = 0.75f;
    }

    @Override
    public ParticleTextureSheet getType() {
        return ParticleTextureSheet.PARTICLE_SHEET_TRANSLUCENT;
    }
}
