package com.damageparticles;

import net.fabricmc.api.ModInitializer;
import net.minecraft.particle.ParticleType;
import net.minecraft.particle.DefaultParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DamageParticlesMod implements ModInitializer {
    public static final String MOD_ID = "damageparticles";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    // Particle types registered on both sides
    public static DefaultParticleType BLOOD_PARTICLE;
    public static DefaultParticleType SPARK_PARTICLE;
    public static DefaultParticleType CRIT_HIT_PARTICLE;
    public static DefaultParticleType SMOKE_HIT_PARTICLE;

    @Override
    public void onInitialize() {
        BLOOD_PARTICLE = Registry.register(
            Registries.PARTICLE_TYPE,
            Identifier.of(MOD_ID, "blood"),
            new DefaultParticleType(false)
        );
        SPARK_PARTICLE = Registry.register(
            Registries.PARTICLE_TYPE,
            Identifier.of(MOD_ID, "spark"),
            new DefaultParticleType(false)
        );
        CRIT_HIT_PARTICLE = Registry.register(
            Registries.PARTICLE_TYPE,
            Identifier.of(MOD_ID, "crit_hit"),
            new DefaultParticleType(false)
        );
        SMOKE_HIT_PARTICLE = Registry.register(
            Registries.PARTICLE_TYPE,
            Identifier.of(MOD_ID, "smoke_hit"),
            new DefaultParticleType(false)
        );

        LOGGER.info("Damage Particles Mod initialized!");
    }
}
