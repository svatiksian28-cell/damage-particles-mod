# 🩸 Damage Particles Mod — Minecraft 1.21.1 Fabric

Мод добавляет кастомные частицы **всем мобам** при получении урона.

## Частицы

| Тип | Описание | Когда |
|-----|----------|-------|
| 🩸 Blood | Красные капли крови разлетаются в стороны | При любом уроне |
| ✨ Spark | Жёлто-оранжевые искры | При любом уроне |
| 💨 Smoke | Серое облачко удара | При любом уроне |
| ⭐ Crit | Золотые звёзды | При уроне 5+ HP |

## Установка

1. Установите [Fabric Loader](https://fabricmc.net/use/) для Minecraft 1.21.1
2. Установите [Fabric API](https://modrinth.com/mod/fabric-api)
3. Скопируйте `.jar` в папку `mods/`

## Сборка

```bash
./gradlew build
```

Готовый jar будет в `build/libs/damage-particles-1.0.0.jar`

## Структура проекта

```
src/main/java/com/damageparticles/
├── DamageParticlesMod.java          ← регистрация типов частиц
├── DamageParticlesClient.java       ← регистрация фабрик (клиент)
├── mixin/
│   └── LivingEntityMixin.java       ← перехват получения урона
└── particle/
    ├── BloodParticle.java
    ├── SparkParticle.java
    ├── CritHitParticle.java
    └── SmokeHitParticle.java

src/main/resources/assets/damageparticles/
├── particles/          ← описание анимаций частиц
│   ├── blood.json
│   ├── spark.json
│   ├── crit_hit.json
│   └── smoke_hit.json
└── textures/particle/  ← PNG спрайты (8x8, 4 кадра каждый)
    ├── damage_blood_0-3.png
    ├── damage_spark_0-3.png
    ├── damage_crit_0-3.png
    └── damage_smoke_0-3.png
```

## Требования

- Minecraft 1.21.1
- Fabric Loader ≥ 0.16.5
- Fabric API
- Java 21
