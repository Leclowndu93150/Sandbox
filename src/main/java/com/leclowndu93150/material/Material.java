package com.leclowndu93150.material;

import com.leclowndu93150.material.behavior.*;

public enum Material {
    AIR(MaterialProperties.builder()
            .density(0)
            .state(MaterialState.GAS)
            .baseColor(0xFF1a1a2e)
            .build()),

    SAND(MaterialProperties.builder()
            .density(150)
            .state(MaterialState.POWDER)
            .baseColor(0xFFe6c86e)
            .build()),

    WATER(MaterialProperties.builder()
            .density(100)
            .state(MaterialState.LIQUID)
            .baseColor(0xFF3498db)
            .dispersion(5)
            .conductive(true)
            .build()),

    STONE(MaterialProperties.builder()
            .density(250)
            .state(MaterialState.SOLID)
            .baseColor(0xFF7f8c8d)
            .build()),

    FIRE(MaterialProperties.builder()
            .density(-50)
            .state(MaterialState.GAS)
            .baseColor(0xFFff6b35)
            .lifetime(30)
            .heatLevel(1.0f)
            .build()),

    SMOKE(MaterialProperties.builder()
            .density(-30)
            .state(MaterialState.GAS)
            .baseColor(0xFF4a4a4a)
            .lifetime(60)
            .build()),

    OIL(MaterialProperties.builder()
            .density(80)
            .state(MaterialState.LIQUID)
            .baseColor(0xFF2c1810)
            .flammable(true)
            .dispersion(3)
            .build()),

    LAVA(MaterialProperties.builder()
            .density(200)
            .state(MaterialState.LIQUID)
            .baseColor(0xFFff4500)
            .dispersion(2)
            .heatLevel(0.8f)
            .build()),

    STEAM(MaterialProperties.builder()
            .density(-40)
            .state(MaterialState.GAS)
            .baseColor(0xFFb8d4e3)
            .lifetime(100)
            .build()),

    ACID(MaterialProperties.builder()
            .density(110)
            .state(MaterialState.LIQUID)
            .baseColor(0xFF39ff14)
            .dispersion(4)
            .build()),

    GLASS(MaterialProperties.builder()
            .density(250)
            .state(MaterialState.SOLID)
            .baseColor(0xFFadd8e6)
            .build()),

    WOOD(MaterialProperties.builder()
            .density(200)
            .state(MaterialState.SOLID)
            .baseColor(0xFF8b4513)
            .flammable(true)
            .build()),

    GRASS(MaterialProperties.builder()
            .density(50)
            .state(MaterialState.POWDER)
            .baseColor(0xFF228b22)
            .flammable(true)
            .build()),

    SALT(MaterialProperties.builder()
            .density(140)
            .state(MaterialState.POWDER)
            .baseColor(0xFFfafafa)
            .build()),

    ICE(MaterialProperties.builder()
            .density(90)
            .state(MaterialState.SOLID)
            .baseColor(0xFFa5f2f3)
            .build()),

    GUNPOWDER(MaterialProperties.builder()
            .density(130)
            .state(MaterialState.POWDER)
            .baseColor(0xFF2f2f2f)
            .flammable(true)
            .build()),

    METAL(MaterialProperties.builder()
            .density(300)
            .state(MaterialState.SOLID)
            .baseColor(0xFFc0c0c0)
            .conductive(true)
            .build()),

    EMBER(MaterialProperties.builder()
            .density(180)
            .state(MaterialState.POWDER)
            .baseColor(0xFFff8c00)
            .lifetime(80)
            .heatLevel(0.5f)
            .build()),

    OBSIDIAN(MaterialProperties.builder()
            .density(300)
            .state(MaterialState.SOLID)
            .baseColor(0xFF1a0a2e)
            .build()),

    MOLTEN_METAL(MaterialProperties.builder()
            .density(350)
            .state(MaterialState.LIQUID)
            .baseColor(0xFFff6600)
            .dispersion(1)
            .heatLevel(0.9f)
            .build()),

    // === NATURE ===
    DIRT(MaterialProperties.builder()
            .density(160)
            .state(MaterialState.POWDER)
            .baseColor(0xFF8B5A2B)
            .build()),

    MUD(MaterialProperties.builder()
            .density(170)
            .state(MaterialState.LIQUID)
            .baseColor(0xFF5C4033)
            .dispersion(2)
            .build()),

    SEED(MaterialProperties.builder()
            .density(80)
            .state(MaterialState.POWDER)
            .baseColor(0xFF355E3B)
            .flammable(true)
            .build()),

    PLANT(MaterialProperties.builder()
            .density(50)
            .state(MaterialState.SOLID)
            .baseColor(0xFF228B22)
            .flammable(true)
            .build()),

    FLOWER(MaterialProperties.builder()
            .density(40)
            .state(MaterialState.SOLID)
            .baseColor(0xFFFF69B4)
            .flammable(true)
            .build()),

    ASH(MaterialProperties.builder()
            .density(40)
            .state(MaterialState.POWDER)
            .baseColor(0xFF696969)
            .build()),

    // === WEATHER ===
    CLOUD(MaterialProperties.builder()
            .density(-20)
            .state(MaterialState.GAS)
            .baseColor(0xFFE0E0E0)
            .build()),

    SNOW(MaterialProperties.builder()
            .density(60)
            .state(MaterialState.POWDER)
            .baseColor(0xFFFFFAFA)
            .build()),

    // === ENERGY ===
    ELECTRICITY(MaterialProperties.builder()
            .density(-100)
            .state(MaterialState.GAS)
            .baseColor(0xFFFFFF00)
            .lifetime(3)
            .build()),

    // === CHEMISTRY ===
    RUST(MaterialProperties.builder()
            .density(280)
            .state(MaterialState.SOLID)
            .baseColor(0xFFB7410E)
            .build()),

    CONCRETE_POWDER(MaterialProperties.builder()
            .density(180)
            .state(MaterialState.POWDER)
            .baseColor(0xFFA9A9A9)
            .build()),

    CONCRETE(MaterialProperties.builder()
            .density(280)
            .state(MaterialState.SOLID)
            .baseColor(0xFF808080)
            .build()),

    // === CHAOS ===
    CLONE(MaterialProperties.builder()
            .density(100)
            .state(MaterialState.SOLID)
            .baseColor(0xFFFF00FF)
            .build()),

    VOID(MaterialProperties.builder()
            .density(1000)
            .state(MaterialState.SOLID)
            .baseColor(0xFF0a0a0a)
            .build()),

    VIRUS(MaterialProperties.builder()
            .density(90)
            .state(MaterialState.POWDER)
            .baseColor(0xFF9932CC)
            .build()),

    NITRO(MaterialProperties.builder()
            .density(120)
            .state(MaterialState.LIQUID)
            .baseColor(0xFFADD8E6)
            .flammable(true)
            .dispersion(2)
            .build()),

    // === SPAWNERS ===
    FAUCET(MaterialProperties.builder()
            .density(500)
            .state(MaterialState.SOLID)
            .baseColor(0xFF4169E1)
            .spawner(true)
            .build()),

    DRAIN(MaterialProperties.builder()
            .density(500)
            .state(MaterialState.SOLID)
            .baseColor(0xFF8B0000)
            .build()),

    // === TOOLS ===
    HEAT_TOOL(MaterialProperties.builder()
            .density(0)
            .state(MaterialState.GAS)
            .baseColor(0xFFff4400)
            .tool(true)
            .build()),

    COLD_TOOL(MaterialProperties.builder()
            .density(0)
            .state(MaterialState.GAS)
            .baseColor(0xFF00ddff)
            .tool(true)
            .build()),

    SPARK_TOOL(MaterialProperties.builder()
            .density(0)
            .state(MaterialState.GAS)
            .baseColor(0xFFffff00)
            .tool(true)
            .build()),

    WIND_RIGHT_TOOL(MaterialProperties.builder()
            .density(0)
            .state(MaterialState.GAS)
            .baseColor(0xFF90EE90)
            .tool(true)
            .build()),

    WIND_LEFT_TOOL(MaterialProperties.builder()
            .density(0)
            .state(MaterialState.GAS)
            .baseColor(0xFF98FB98)
            .tool(true)
            .build());

    private final MaterialProperties properties;
    private MaterialBehavior behavior;
    private Material heatsTo;
    private Material coolsTo;
    private Material decaysTo;
    private Material spawns;
    private float transformResistance = 0.3f;

    static {
        // Water cycle
        WATER.heatsTo = STEAM;
        WATER.coolsTo = ICE;
        ICE.heatsTo = WATER;
        STEAM.coolsTo = WATER;
        STEAM.decaysTo = WATER;
        CLOUD.decaysTo = WATER;

        // Snow
        SNOW.heatsTo = WATER;

        // Lava cycle
        LAVA.coolsTo = OBSIDIAN;
        OBSIDIAN.heatsTo = LAVA;
        OBSIDIAN.transformResistance = 0.05f;

        // Stone
        STONE.heatsTo = LAVA;
        STONE.transformResistance = 0.03f;

        // Sand -> Glass -> Lava
        SAND.heatsTo = GLASS;
        SAND.transformResistance = 0.1f;
        GLASS.heatsTo = LAVA;
        GLASS.transformResistance = 0.02f;

        // Metal cycle
        METAL.heatsTo = MOLTEN_METAL;
        METAL.transformResistance = 0.02f;
        MOLTEN_METAL.coolsTo = METAL;
        RUST.heatsTo = MOLTEN_METAL;
        RUST.transformResistance = 0.01f;

        // Fire/Smoke/Ember
        FIRE.coolsTo = SMOKE;
        FIRE.decaysTo = SMOKE;
        SMOKE.coolsTo = WATER;
        SMOKE.decaysTo = ASH;
        EMBER.coolsTo = ASH;
        EMBER.heatsTo = FIRE;
        EMBER.decaysTo = ASH;

        // Flammables -> Fire
        OIL.heatsTo = FIRE;
        WOOD.heatsTo = FIRE;
        WOOD.decaysTo = ASH;
        GRASS.heatsTo = FIRE;
        GUNPOWDER.heatsTo = FIRE;
        PLANT.heatsTo = FIRE;
        PLANT.decaysTo = ASH;
        FLOWER.heatsTo = FIRE;
        SEED.heatsTo = FIRE;
        NITRO.heatsTo = FIRE;

        // Nature
        DIRT.coolsTo = MUD;
        MUD.heatsTo = DIRT;
        SEED.decaysTo = PLANT;

        // Concrete
        CONCRETE_POWDER.coolsTo = CONCRETE;

        // Spawners
        FAUCET.spawns = WATER;

        // Electricity
        ELECTRICITY.decaysTo = AIR;
    }

    Material(MaterialProperties properties) {
        this.properties = properties;
    }

    public MaterialProperties getProperties() {
        return properties;
    }

    public MaterialBehavior getBehavior() {
        if (behavior == null) {
            behavior = createDefaultBehavior();
        }
        return behavior;
    }

    public void setBehavior(MaterialBehavior behavior) {
        this.behavior = behavior;
    }

    private MaterialBehavior createDefaultBehavior() {
        if (this == FIRE || this == EMBER) {
            return new FireBehavior();
        }
        if (this == PLANT || this == SEED) {
            return new PlantBehavior();
        }
        if (this == CLOUD) {
            return new CloudBehavior();
        }
        if (this == CLONE) {
            return new CloneBehavior();
        }
        if (this == VOID) {
            return new VoidBehavior();
        }
        if (this == VIRUS) {
            return new VirusBehavior();
        }
        if (this == ELECTRICITY) {
            return new ElectricityBehavior();
        }
        if (this == FAUCET) {
            return new FaucetBehavior();
        }
        if (this == DRAIN) {
            return new DrainBehavior();
        }
        return switch (properties.state) {
            case POWDER -> new PowderBehavior();
            case LIQUID -> new LiquidBehavior();
            case GAS -> new GasBehavior();
            case SOLID -> new SolidBehavior();
        };
    }

    public int getColor() {
        return properties.baseColor;
    }

    public int getDensity() {
        return properties.density;
    }

    public MaterialState getState() {
        return properties.state;
    }

    public boolean isFlammable() {
        return properties.flammable;
    }

    public int getLifetime() {
        return properties.lifetime;
    }

    public int getDispersion() {
        return properties.dispersion;
    }

    public float getHeatLevel() {
        return properties.heatLevel;
    }

    public boolean isTool() {
        return properties.tool;
    }

    public boolean isConductive() {
        return properties.conductive;
    }

    public boolean isSpawner() {
        return properties.spawner;
    }

    public Material getHeatsTo() {
        return heatsTo;
    }

    public Material getCoolsTo() {
        return coolsTo;
    }

    public Material getDecaysTo() {
        return decaysTo;
    }

    public Material getSpawns() {
        return spawns;
    }

    public void setSpawns(Material m) {
        this.spawns = m;
    }

    public float getTransformResistance() {
        return transformResistance;
    }

    public boolean canHeat() {
        return heatsTo != null;
    }

    public boolean canCool() {
        return coolsTo != null;
    }

    public boolean hasDecay() {
        return decaysTo != null && properties.lifetime > 0;
    }
}
