package com.damageparticles.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.particle.*;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.DefaultParticleType;

@Environment(EnvType.CLIENT)
public class BloodParticle extends SpriteBillboardParticle {

    private final SpriteProvider spriteProvider;

    protected BloodParticle(ClientWorld world, double x, double y, double z,
                             double vx, double vy, double vz, SpriteProvider spriteProvider) {
        super(world, x, y, z, vx, vy, vz);
        this.spriteProvider = spriteProvider;
        this.maxAge = 12 + world.random.nextInt(8);
        this.gravityStrength = 0.8f;
        this.scale = 0.15f + world.random.nextFloat() * 0.1f;
        this.red = 0.8f;
        this.green = 0.0f;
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
            return new BloodParticle(world, x, y, z, vx, vy, vz, spriteProvider);
        }
    }
}
