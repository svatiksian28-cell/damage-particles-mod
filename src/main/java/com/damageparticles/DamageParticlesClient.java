package com.damageparticles;

import com.damageparticles.particle.BloodParticle;
import com.damageparticles.particle.SparkParticle;
import com.damageparticles.particle.CritHitParticle;
import com.damageparticles.particle.SmokeHitParticle;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;

public class DamageParticlesClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ParticleFactoryRegistry.getInstance().register(
            DamageParticlesMod.BLOOD_PARTICLE, BloodParticle.Factory::new
        );
        ParticleFactoryRegistry.getInstance().register(
            DamageParticlesMod.SPARK_PARTICLE, SparkParticle.Factory::new
        );
        ParticleFactoryRegistry.getInstance().register(
            DamageParticlesMod.CRIT_HIT_PARTICLE, CritHitParticle.Factory::new
        );
        ParticleFactoryRegistry.getInstance().register(
            DamageParticlesMod.SMOKE_HIT_PARTICLE, SmokeHitParticle.Factory::new
        );
    }
}
