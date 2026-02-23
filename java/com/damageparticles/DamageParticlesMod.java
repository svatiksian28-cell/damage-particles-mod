package com.damageparticles;

import net.fabricmc.api.ModInitializer;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DamageParticlesMod implements ModInitializer {
    public static final String MOD_ID = "damageparticles";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static SimpleParticleType BLOOD_PARTICLE;
    public static SimpleParticleType SPARK_PARTICLE;
    public static SimpleParticleType CRIT_HIT_PARTICLE;
    public static SimpleParticleType SMOKE_HIT_PARTICLE;

    @Override
    public void onInitialize() {
        BLOOD_PARTICLE = Registry.register(Registries.PARTICLE_TYPE, Identifier.of(MOD_ID, "blood"), new SimpleParticleType(false));
        SPARK_PARTICLE = Registry.register(Registries.PARTICLE_TYPE, Identifier.of(MOD_ID, "spark"), new SimpleParticleType(false));
        CRIT_HIT_PARTICLE = Registry.register(Registries.PARTICLE_TYPE, Identifier.of(MOD_ID, "crit_hit"), new SimpleParticleType(false));
        SMOKE_HIT_PARTICLE = Registry.register(Registries.PARTICLE_TYPE, Identifier.of(MOD_ID, "smoke_hit"), new SimpleParticleType(false));
        LOGGER.info("Damage Particles Mod initialized!");
    }
}
