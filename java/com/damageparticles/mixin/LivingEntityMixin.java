package com.damageparticles.mixin;

import com.damageparticles.DamageParticlesMod;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {

    @Inject(method = "damage", at = @At("TAIL"))
    private void onDamage(ServerWorld world, DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValue()) return;

        LivingEntity entity = (LivingEntity)(Object)this;
        double x = entity.getX();
        double y = entity.getY() + entity.getHeight() * 0.6;
        double z = entity.getZ();

        int bloodCount = Math.min(12, Math.max(3, (int)(amount * 1.5)));
        for (int i = 0; i < bloodCount; i++) {
            double vx = (world.random.nextDouble() - 0.5) * 0.4;
            double vy = world.random.nextDouble() * 0.3 + 0.1;
            double vz = (world.random.nextDouble() - 0.5) * 0.4;
            world.spawnParticles(DamageParticlesMod.BLOOD_PARTICLE, x, y, z, 1, vx, vy, vz, 0.0);
        }

        int sparkCount = Math.min(8, Math.max(2, (int)(amount)));
        for (int i = 0; i < sparkCount; i++) {
            double vx = (world.random.nextDouble() - 0.5) * 0.6;
            double vy = world.random.nextDouble() * 0.4 + 0.05;
            double vz = (world.random.nextDouble() - 0.5) * 0.6;
            world.spawnParticles(DamageParticlesMod.SPARK_PARTICLE, x, y, z, 1, vx, vy, vz, 0.0);
        }

        world.spawnParticles(DamageParticlesMod.SMOKE_HIT_PARTICLE, x, y, z, 3, 0.15, 0.1, 0.15, 0.0);

        if (amount >= 5.0f) {
            world.spawnParticles(DamageParticlesMod.CRIT_HIT_PARTICLE, x, y + 0.3, z, 5, 0.2, 0.2, 0.2, 0.0);
        }
    }
}
