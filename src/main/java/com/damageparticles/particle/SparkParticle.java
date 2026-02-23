package com.damageparticles.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.particle.*;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.DefaultParticleType;

@Environment(EnvType.CLIENT)
public class SparkParticle extends SpriteBillboardParticle {

    private final SpriteProvider spriteProvider;

    protected SparkParticle(ClientWorld world, double x, double y, double z,
                             double vx, double vy, double vz, SpriteProvider spriteProvider) {
        super(world, x, y, z, vx, vy, vz);
        this.spriteProvider = spriteProvider;
        this.maxAge = 8 + world.random.nextInt(6);
        this.gravityStrength = 0.3f;
        this.scale = 0.12f + world.random.nextFloat() * 0.08f;
        // Yellow/orange spark color
        this.red = 1.0f;
        this.green = 0.8f + world.random.nextFloat() * 0.2f;
        this.blue = 0.0f;
        this.velocityX = vx;
        this.velocityY = vy;
        this.velocityZ = vz;
        this.setSpriteForAge(spriteProvider);
    }

    @Override
    public ParticleTextureSheet getType() {
        return ParticleTextureSheet.PARTICLE_SHEET_TRANSLUCENT;
    }

    @Override
    public void tick() {
        super.tick();
        this.setSpriteForAge(spriteProvider);
        this.alpha = 1.0f - (float)this.age / (float)this.maxAge;
        // Slow down quickly
        this.velocityX *= 0.85;
        this.velocityZ *= 0.85;
    }

    @Environment(EnvType.CLIENT)
    public static class Factory implements ParticleFactory<DefaultParticleType> {
        private final SpriteProvider spriteProvider;

        public Factory(SpriteProvider spriteProvider) {
            this.spriteProvider = spriteProvider;
        }

        @Override
        public Particle createParticle(DefaultParticleType type, ClientWorld world,
                                       double x, double y, double z,
                                       double vx, double vy, double vz) {
            return new SparkParticle(world, x, y, z, vx, vy, vz, spriteProvider);
        }
    }
}
