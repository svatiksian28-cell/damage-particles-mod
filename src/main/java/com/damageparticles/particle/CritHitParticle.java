package com.damageparticles.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.particle.*;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.DefaultParticleType;

@Environment(EnvType.CLIENT)
public class CritHitParticle extends SpriteBillboardParticle {

    private final SpriteProvider spriteProvider;

    protected CritHitParticle(ClientWorld world, double x, double y, double z,
                               double vx, double vy, double vz, SpriteProvider spriteProvider) {
        super(world, x, y, z, vx, vy, vz);
        this.spriteProvider = spriteProvider;
        this.maxAge = 14 + world.random.nextInt(6);
        this.gravityStrength = 0.0f;
        this.scale = 0.2f + world.random.nextFloat() * 0.1f;
        this.red = 1.0f;
        this.green = 0.9f;
        this.blue = 0.1f;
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
        // Float upward slightly
        this.velocityY += 0.005;
        this.velocityX *= 0.9;
        this.velocityZ *= 0.9;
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
            return new CritHitParticle(world, x, y, z, vx, vy, vz, spriteProvider);
        }
    }
}
