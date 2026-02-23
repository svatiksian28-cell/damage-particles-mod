package com.damageparticles.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.particle.*;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.DefaultParticleType;

@Environment(EnvType.CLIENT)
public class SmokeHitParticle extends SpriteBillboardParticle {

    private final SpriteProvider spriteProvider;

    protected SmokeHitParticle(ClientWorld world, double x, double y, double z,
                                double vx, double vy, double vz, SpriteProvider spriteProvider) {
        super(world, x, y, z, vx, vy, vz);
        this.spriteProvider = spriteProvider;
        this.maxAge = 10 + world.random.nextInt(8);
        this.gravityStrength = -0.05f; // floats up
        this.scale = 0.25f + world.random.nextFloat() * 0.15f;
        float gray = 0.4f + world.random.nextFloat() * 0.3f;
        this.red = gray;
        this.green = gray;
        this.blue = gray;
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
        this.alpha = 0.6f * (1.0f - (float)this.age / (float)this.maxAge);
        this.scale *= 1.03f; // expand
        this.velocityX *= 0.88;
        this.velocityZ *= 0.88;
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
            return new SmokeHitParticle(world, x, y, z, vx, vy, vz, spriteProvider);
        }
    }
}
