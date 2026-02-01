package net.pozzums.poxium.event;

import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.world.World;
import net.pozzums.poxium.effect.ModEffects;
import net.pozzums.poxium.item.ModItems;
import net.pozzums.poxium.particle.ModParticles;

public class ModEvents {

    private static final int MAX_LEVEL = 15;
    private static final int EFFECT_DURATION = 100;

    public static void register() {
        AttackEntityCallback.EVENT.register(ModEvents::onAttack);
    }

    private static ActionResult onAttack(
            PlayerEntity player,
            World world,
            net.minecraft.util.Hand hand,
            net.minecraft.entity.Entity entity,
            net.minecraft.util.hit.EntityHitResult hitResult
    ) {
        if (world.isClient()) return ActionResult.PASS;
        if (!(entity instanceof LivingEntity target)) return ActionResult.PASS;
        if (player.getMainHandStack().getItem() != ModItems.POXIUM_SWORD)
            return ActionResult.PASS;

        StatusEffectInstance current =
                target.getStatusEffect(ModEffects.POXIUM_BLIGHT);

        int amplifier = current == null
                ? 0
                : Math.min(current.getAmplifier() + 1, MAX_LEVEL - 1);

        target.addStatusEffect(new StatusEffectInstance(
                ModEffects.POXIUM_BLIGHT,
                EFFECT_DURATION,
                amplifier,
                false,
                true,
                true
        ));

        int level = amplifier + 1;

        ServerWorld serverWorld = (ServerWorld) world;

        int count = Math.min(40, 4 + level * 2);

        // velocityX encodes level for client factory
        serverWorld.spawnParticles(
                ModParticles.POXIUM_HIT,
                target.getX(),
                target.getBodyY(0.7),
                target.getZ(),
                count,
                level,        // ← encoded level
                0.7,
                0.5,
                0.09
        );

        return ActionResult.PASS;
    }
}
