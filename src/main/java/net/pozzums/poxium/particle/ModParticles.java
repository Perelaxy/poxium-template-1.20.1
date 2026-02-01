package net.pozzums.poxium.particle;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.particle.DefaultParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModParticles {

    public static final DefaultParticleType POXIUM_HIT =
            FabricParticleTypes.simple();

    public static void register() {
        Registry.register(
                Registries.PARTICLE_TYPE,
                new Identifier("poxium", "poxium_hit"),
                POXIUM_HIT
        );
    }
}
