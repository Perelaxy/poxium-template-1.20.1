package net.pozzums.poxium.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.pozzums.poxium.effect.ModEffects;
import net.pozzums.poxium.item.ModItems;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LivingEntity.class)
public class PoxiumSwordDamageMixin {

    @ModifyVariable(
            method = "damage",
            at = @At("HEAD"),
            argsOnly = true
    )
    private float poxiumDamageBonus(float amount, DamageSource source) {
        if (!(source.getAttacker() instanceof LivingEntity attacker)) {
            return amount;
        }

        if (attacker.getMainHandStack().getItem() != ModItems.POXIUM_SWORD) {
            return amount;
        }

        LivingEntity target = (LivingEntity) (Object) this;
        StatusEffectInstance effect = target.getStatusEffect(ModEffects.POXIUM_BLIGHT);

        if (effect == null) return amount;

        int level = effect.getAmplifier() + 1; // 1–15

        // Balanced scaling
        amount += level * 0.5f; // level 15 = +7.5 damage

        return amount;
    }
}
