package com.leclowndu93150.world;

import com.leclowndu93150.material.Material;
import com.leclowndu93150.material.MaterialState;

import java.util.concurrent.ThreadLocalRandom;

public class PixelWorld {
    private final int width;
    private final int height;
    private final int size;

    private final byte[] materials;
    private final int[] colors;
    private final short[] lifetimes;
    private final long[] updated;

    private long currentTick = 0;
    private boolean scanLeftToRight = true;

    private static final int[] NEIGHBOR_DX = {-1, 0, 1, -1, 1, -1, 0, 1};
    private static final int[] NEIGHBOR_DY = {-1, -1, -1, 0, 0, 1, 1, 1};

    private static final byte[] DENSITIES;
    private static final byte[] STATES;
    private static final byte[] HEATS_TO;
    private static final byte[] COOLS_TO;
    private static final byte[] DECAYS_TO;
    private static final byte[] DISPERSIONS;
    private static final short[] DEFAULT_LIFETIMES;
    private static final float[] HEAT_LEVELS;
    private static final float[] TRANSFORM_RESIST;
    private static final boolean[] FLAMMABLES;
    private static final boolean[] CONDUCTIVES;
    private static final int[] BASE_COLORS;
    private static final byte[][] REACTIONS;

    private static final byte AIR = (byte) Material.AIR.ordinal();
    private static final byte FIRE = (byte) Material.FIRE.ordinal();
    private static final byte SMOKE = (byte) Material.SMOKE.ordinal();
    private static final byte STEAM = (byte) Material.STEAM.ordinal();
    private static final byte WATER = (byte) Material.WATER.ordinal();
    private static final byte STONE = (byte) Material.STONE.ordinal();
    private static final byte LAVA = (byte) Material.LAVA.ordinal();
    private static final byte GLASS = (byte) Material.GLASS.ordinal();
    private static final byte ICE = (byte) Material.ICE.ordinal();
    private static final byte GUNPOWDER = (byte) Material.GUNPOWDER.ordinal();
    private static final byte NITRO = (byte) Material.NITRO.ordinal();
    private static final byte MUD = (byte) Material.MUD.ordinal();
    private static final byte RUST = (byte) Material.RUST.ordinal();
    private static final byte CONCRETE = (byte) Material.CONCRETE.ordinal();
    private static final byte ASH = (byte) Material.ASH.ordinal();
    private static final byte METAL = (byte) Material.METAL.ordinal();
    private static final byte EMBER = (byte) Material.EMBER.ordinal();
    private static final byte PLANT = (byte) Material.PLANT.ordinal();
    private static final byte SEED = (byte) Material.SEED.ordinal();
    private static final byte FLOWER = (byte) Material.FLOWER.ordinal();
    private static final byte DIRT = (byte) Material.DIRT.ordinal();
    private static final byte GRASS = (byte) Material.GRASS.ordinal();
    private static final byte CLOUD = (byte) Material.CLOUD.ordinal();
    private static final byte SNOW = (byte) Material.SNOW.ordinal();
    private static final byte CLONE = (byte) Material.CLONE.ordinal();
    private static final byte VOID = (byte) Material.VOID.ordinal();
    private static final byte VIRUS = (byte) Material.VIRUS.ordinal();
    private static final byte FAUCET = (byte) Material.FAUCET.ordinal();
    private static final byte DRAIN = (byte) Material.DRAIN.ordinal();
    private static final byte ACID = (byte) Material.ACID.ordinal();

    private static final byte STATE_SOLID = (byte) MaterialState.SOLID.ordinal();
    private static final byte STATE_POWDER = (byte) MaterialState.POWDER.ordinal();
    private static final byte STATE_LIQUID = (byte) MaterialState.LIQUID.ordinal();
    private static final byte STATE_GAS = (byte) MaterialState.GAS.ordinal();

    static {
        Material[] mats = Material.values();
        int n = mats.length;

        DENSITIES = new byte[n];
        STATES = new byte[n];
        HEATS_TO = new byte[n];
        COOLS_TO = new byte[n];
        DECAYS_TO = new byte[n];
        DISPERSIONS = new byte[n];
        DEFAULT_LIFETIMES = new short[n];
        HEAT_LEVELS = new float[n];
        TRANSFORM_RESIST = new float[n];
        FLAMMABLES = new boolean[n];
        CONDUCTIVES = new boolean[n];
        BASE_COLORS = new int[n];

        for (int i = 0; i < n; i++) {
            Material m = mats[i];
            int d = m.getDensity();
            DENSITIES[i] = (byte) Math.max(-128, Math.min(127, d / 3));
            STATES[i] = (byte) m.getState().ordinal();
            HEATS_TO[i] = m.getHeatsTo() != null ? (byte) m.getHeatsTo().ordinal() : -1;
            COOLS_TO[i] = m.getCoolsTo() != null ? (byte) m.getCoolsTo().ordinal() : -1;
            DECAYS_TO[i] = m.getDecaysTo() != null ? (byte) m.getDecaysTo().ordinal() : -1;
            DISPERSIONS[i] = (byte) m.getDispersion();
            DEFAULT_LIFETIMES[i] = (short) m.getLifetime();
            HEAT_LEVELS[i] = m.getHeatLevel();
            TRANSFORM_RESIST[i] = m.getTransformResistance();
            FLAMMABLES[i] = m.isFlammable();
            CONDUCTIVES[i] = m.isConductive();
            BASE_COLORS[i] = m.getColor();
        }

        REACTIONS = new byte[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                REACTIONS[i][j] = -1;
            }
        }

        int WATER_ORD = Material.WATER.ordinal();
        int LAVA_ORD = Material.LAVA.ordinal();
        int SALT_ORD = Material.SALT.ordinal();
        int ACID_ORD = Material.ACID.ordinal();
        int FIRE_ORD = Material.FIRE.ordinal();
        int DIRT_ORD = Material.DIRT.ordinal();
        int METAL_ORD = Material.METAL.ordinal();
        int SNOW_ORD = Material.SNOW.ordinal();
        int ICE_ORD = Material.ICE.ordinal();
        int SAND_ORD = Material.SAND.ordinal();
        int STONE_ORD = Material.STONE.ordinal();
        int WOOD_ORD = Material.WOOD.ordinal();
        int PLANT_ORD = Material.PLANT.ordinal();
        int VIRUS_ORD = Material.VIRUS.ordinal();
        int CONCRETE_P_ORD = Material.CONCRETE_POWDER.ordinal();

        REACTIONS[WATER_ORD][LAVA_ORD] = 1;
        REACTIONS[LAVA_ORD][WATER_ORD] = 2;
        REACTIONS[WATER_ORD][SALT_ORD] = 3;
        REACTIONS[ACID_ORD][STONE_ORD] = 4;
        REACTIONS[ACID_ORD][METAL_ORD] = 5;
        REACTIONS[ACID_ORD][WOOD_ORD] = 6;
        REACTIONS[LAVA_ORD][ICE_ORD] = 7;
        REACTIONS[LAVA_ORD][SAND_ORD] = 8;
        REACTIONS[WATER_ORD][FIRE_ORD] = 9;
        REACTIONS[WATER_ORD][DIRT_ORD] = 10;
        REACTIONS[WATER_ORD][METAL_ORD] = 11;
        REACTIONS[WATER_ORD][CONCRETE_P_ORD] = 12;
        REACTIONS[ACID_ORD][PLANT_ORD] = 13;
        REACTIONS[ACID_ORD][VIRUS_ORD] = 14;
        REACTIONS[FIRE_ORD][VIRUS_ORD] = 14;
        REACTIONS[LAVA_ORD][SNOW_ORD] = 15;
        REACTIONS[WATER_ORD][SNOW_ORD] = 16;
    }

    public PixelWorld(int width, int height) {
        this.width = width;
        this.height = height;
        this.size = width * height;

        this.materials = new byte[size];
        this.colors = new int[size];
        this.lifetimes = new short[size];
        this.updated = new long[(size + 63) >> 6];

        int airColor = BASE_COLORS[AIR];
        for (int i = 0; i < size; i++) {
            materials[i] = AIR;
            colors[i] = airColor;
        }
    }

    private static final boolean[] CAN_REACT;
    private static final boolean[] IS_ACTIVE;

    static {
        Material[] mats = Material.values();
        int n = mats.length;
        CAN_REACT = new boolean[n];
        IS_ACTIVE = new boolean[n];

        for (int i = 0; i < n; i++) {
            Material m = mats[i];
            CAN_REACT[i] = m.getHeatLevel() > 0 || m == Material.WATER || m == Material.ACID ||
                           m == Material.LAVA || m == Material.FIRE;
            IS_ACTIVE[i] = m.getState() != MaterialState.SOLID ||
                           m == Material.CLONE || m == Material.VOID || m == Material.DRAIN ||
                           m == Material.FAUCET || m == Material.PLANT || m == Material.SEED;
        }
    }

    public void update() {
        currentTick++;

        long[] upd = updated;
        int updLen = upd.length;
        for (int i = 0; i < updLen; i++) {
            upd[i] = 0L;
        }

        int h = height;
        int w = width;
        byte[] mats = materials;
        ThreadLocalRandom rng = ThreadLocalRandom.current();

        if (scanLeftToRight) {
            for (int y = h - 1; y >= 0; y--) {
                int rowStart = y * w;
                for (int x = 0; x < w; x++) {
                    int idx = rowStart + x;
                    byte mat = mats[idx];
                    if (mat != AIR && IS_ACTIVE[mat & 0xFF] && !isUpdatedFast(idx, upd)) {
                        updatePixelFast(x, y, idx, mat, rng);
                    }
                }
            }
        } else {
            for (int y = h - 1; y >= 0; y--) {
                int rowStart = y * w;
                for (int x = w - 1; x >= 0; x--) {
                    int idx = rowStart + x;
                    byte mat = mats[idx];
                    if (mat != AIR && IS_ACTIVE[mat & 0xFF] && !isUpdatedFast(idx, upd)) {
                        updatePixelFast(x, y, idx, mat, rng);
                    }
                }
            }
        }

        scanLeftToRight = !scanLeftToRight;
    }

    private boolean isUpdatedFast(int idx, long[] upd) {
        return (upd[idx >> 6] & (1L << (idx & 63))) != 0;
    }

    private boolean isUpdated(int idx) {
        int wordIdx = idx >> 6;
        long mask = 1L << (idx & 63);
        return (updated[wordIdx] & mask) != 0;
    }

    private void markUpdated(int idx) {
        int wordIdx = idx >> 6;
        long mask = 1L << (idx & 63);
        updated[wordIdx] |= mask;
    }

    private void clearUpdated() {
        for (int i = 0; i < updated.length; i++) {
            updated[i] = 0L;
        }
    }

    private void updatePixelFast(int x, int y, int idx, byte mat, ThreadLocalRandom rng) {
        if (CAN_REACT[mat & 0xFF]) {
            processReactionsFast(x, y, idx, mat, rng);
            mat = materials[idx];
            if (mat == AIR) return;
        }

        if (mat == PLANT || mat == SEED) {
            updatePlantFast(x, y, idx, mat, rng);
            return;
        }
        if (mat == CLOUD) {
            updateCloudFast(x, y, idx, rng);
            return;
        }
        if (mat == CLONE) {
            updateCloneFast(x, y, idx, rng);
            return;
        }
        if (mat == VOID) {
            updateVoid(x, y, idx);
            return;
        }
        if (mat == VIRUS) {
            updateVirusFast(x, y, idx, rng);
            return;
        }
        if (mat == FAUCET) {
            updateFaucetFast(x, y, idx, rng);
            return;
        }
        if (mat == DRAIN) {
            updateDrain(x, y, idx);
            return;
        }

        byte state = STATES[mat & 0xFF];

        if (state == STATE_GAS) {
            updateGasFast(x, y, idx, mat, rng);
        } else if (state == STATE_LIQUID) {
            updateLiquidFast(x, y, idx, mat, rng);
        } else if (state == STATE_POWDER) {
            updatePowderFast(x, y, idx, mat, rng);
        }

        if (mat == FIRE || mat == EMBER) {
            updateFireFast(x, y, idx, mat, rng);
        }
    }

    private void updatePowderFast(int x, int y, int idx, byte mat, ThreadLocalRandom rng) {
        int below = y + 1;
        if (below >= height) return;

        byte myDensity = DENSITIES[mat & 0xFF];
        int belowIdx = idx + width;
        byte belowMat = materials[belowIdx];

        if (canDisplace(myDensity, belowMat)) {
            swapFast(idx, belowIdx);
            return;
        }

        int dx = rng.nextBoolean() ? -1 : 1;

        if (x + dx >= 0 && x + dx < width) {
            int diagIdx = belowIdx + dx;
            if (canDisplace(myDensity, materials[diagIdx])) {
                swapFast(idx, diagIdx);
                return;
            }
        }

        dx = -dx;
        if (x + dx >= 0 && x + dx < width) {
            int diagIdx = belowIdx + dx;
            if (canDisplace(myDensity, materials[diagIdx])) {
                swapFast(idx, diagIdx);
            }
        }
    }

    private void updateLiquidFast(int x, int y, int idx, byte mat, ThreadLocalRandom rng) {
        int below = y + 1;
        byte myDensity = DENSITIES[mat & 0xFF];

        if (below < height) {
            int belowIdx = idx + width;

            if (canDisplace(myDensity, materials[belowIdx])) {
                swapFast(idx, belowIdx);
                return;
            }

            int dx = rng.nextBoolean() ? -1 : 1;

            if (x + dx >= 0 && x + dx < width) {
                int diagIdx = belowIdx + dx;
                if (canDisplace(myDensity, materials[diagIdx])) {
                    swapFast(idx, diagIdx);
                    return;
                }
            }

            dx = -dx;
            if (x + dx >= 0 && x + dx < width) {
                int diagIdx = belowIdx + dx;
                if (canDisplace(myDensity, materials[diagIdx])) {
                    swapFast(idx, diagIdx);
                    return;
                }
            }
        }

        byte dispersion = DISPERSIONS[mat & 0xFF];
        int dir = rng.nextBoolean() ? 1 : -1;

        for (int d = 0; d < 2; d++) {
            for (int i = 1; i <= dispersion; i++) {
                int nx = x + dir * i;
                if (nx < 0 || nx >= width) break;

                int nidx = y * width + nx;
                if (canDisplace(myDensity, materials[nidx])) {
                    swapFast(idx, nidx);
                    return;
                }
            }
            dir = -dir;
        }
    }

    private void updateGasFast(int x, int y, int idx, byte mat, ThreadLocalRandom rng) {
        short life = lifetimes[idx];
        if (life > 0) {
            lifetimes[idx] = (short)(life - 1);
            if (lifetimes[idx] <= 0) {
                byte decaysTo = DECAYS_TO[mat & 0xFF];
                setMaterialFast(idx, decaysTo >= 0 ? decaysTo : AIR);
                return;
            }
        }

        int above = y - 1;
        if (above < 0) return;

        byte myDensity = DENSITIES[mat & 0xFF];
        int aboveIdx = idx - width;

        if (canRise(myDensity, materials[aboveIdx])) {
            swapFast(idx, aboveIdx);
            return;
        }

        int dx = rng.nextBoolean() ? -1 : 1;

        if (x + dx >= 0 && x + dx < width) {
            int diagIdx = aboveIdx + dx;
            if (canRise(myDensity, materials[diagIdx])) {
                swapFast(idx, diagIdx);
                return;
            }
        }

        dx = -dx;
        if (x + dx >= 0 && x + dx < width) {
            int diagIdx = aboveIdx + dx;
            if (canRise(myDensity, materials[diagIdx])) {
                swapFast(idx, diagIdx);
                return;
            }
        }

        if (rng.nextInt(10) < 3) {
            int drift = rng.nextBoolean() ? -1 : 1;
            int nx = x + drift;
            if (nx >= 0 && nx < width && materials[idx + drift] == AIR) {
                swapFast(idx, idx + drift);
            }
        }
    }

    private void updatePlantFast(int x, int y, int idx, byte mat, ThreadLocalRandom rng) {
        markUpdated(idx);

        if (mat == SEED) {
            int below = y + 1;
            if (below < height) {
                int belowIdx = idx + width;
                if (materials[belowIdx] == AIR) {
                    swapFast(idx, belowIdx);
                    return;
                }

                byte belowMat = materials[belowIdx];
                boolean onSoil = belowMat == DIRT || belowMat == MUD || belowMat == GRASS;
                boolean nearWater = hasNeighborMat(x, y, WATER) || hasNeighborMat(x, y, MUD);

                if (nearWater && onSoil && rng.nextInt(20) == 0) {
                    setMaterialFast(idx, PLANT);
                }
            }
        } else {
            boolean nearWater = hasNeighborMat(x, y, WATER) || hasNeighborMat(x, y, MUD);

            if (nearWater && rng.nextInt(50) == 0) {
                int above = y - 1;
                if (above >= 0 && materials[idx - width] == AIR) {
                    setMaterialFast(idx - width, rng.nextInt(10) == 0 ? FLOWER : PLANT);
                }
            }

            if (nearWater && rng.nextInt(100) == 0) {
                int dx = rng.nextBoolean() ? -1 : 1;
                int nx = x + dx;
                if (nx >= 0 && nx < width && materials[idx + dx] == AIR) {
                    setMaterialFast(idx + dx, PLANT);
                }
            }
        }
    }

    private void updateCloudFast(int x, int y, int idx, ThreadLocalRandom rng) {
        markUpdated(idx);

        if (y > 50 && rng.nextInt(10) == 0) {
            int above = y - 1;
            if (above >= 0 && materials[idx - width] == AIR) {
                swapFast(idx, idx - width);
                return;
            }
        }

        if (rng.nextInt(10) < 3) {
            int dx = rng.nextInt(3) - 1;
            int nx = x + dx;
            if (nx >= 0 && nx < width && materials[y * width + nx] == AIR) {
                swapFast(idx, y * width + nx);
                return;
            }
        }

        if (rng.nextInt(200) == 0) {
            int below = y + 1;
            if (below < height && materials[idx + width] == AIR) {
                setMaterialFast(idx + width, y < 100 ? SNOW : WATER);
            }
        }

        if (rng.nextInt(100) == 0) {
            boolean nearCloud = false;
            for (int dx = -2; dx <= 2; dx++) {
                if (dx == 0) continue;
                int nx = x + dx;
                if (nx >= 0 && nx < width && materials[y * width + nx] == CLOUD) {
                    nearCloud = true;
                    break;
                }
            }
            if (nearCloud) {
                int dx = rng.nextBoolean() ? -1 : 1;
                int nx = x + dx;
                if (nx >= 0 && nx < width && materials[idx + dx] == AIR) {
                    setMaterialFast(idx + dx, CLOUD);
                }
            }
        }
    }

    private void updateCloneFast(int x, int y, int idx, ThreadLocalRandom rng) {
        markUpdated(idx);

        byte toClone = -1;
        if (y > 0 && materials[idx - width] != AIR && materials[idx - width] != CLONE) toClone = materials[idx - width];
        else if (x < width - 1 && materials[idx + 1] != AIR && materials[idx + 1] != CLONE) toClone = materials[idx + 1];
        else if (y < height - 1 && materials[idx + width] != AIR && materials[idx + width] != CLONE) toClone = materials[idx + width];
        else if (x > 0 && materials[idx - 1] != AIR && materials[idx - 1] != CLONE) toClone = materials[idx - 1];

        if (toClone < 0) return;

        if (rng.nextInt(10) < 3) {
            if (y > 0 && materials[idx - width] == AIR) { setMaterialFast(idx - width, toClone); return; }
            if (x < width - 1 && materials[idx + 1] == AIR) { setMaterialFast(idx + 1, toClone); return; }
            if (y < height - 1 && materials[idx + width] == AIR) { setMaterialFast(idx + width, toClone); return; }
            if (x > 0 && materials[idx - 1] == AIR) { setMaterialFast(idx - 1, toClone); return; }
        }
    }

    private void updateVoid(int x, int y, int idx) {
        markUpdated(idx);

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue;
                int nx = x + dx;
                int ny = y + dy;
                if (nx >= 0 && nx < width && ny >= 0 && ny < height) {
                    int nidx = ny * width + nx;
                    byte nmat = materials[nidx];
                    if (nmat != AIR && nmat != VOID && !Material.values()[nmat & 0xFF].isTool()) {
                        setMaterialFast(nidx, AIR);
                    }
                }
            }
        }
    }

    private void updateVirusFast(int x, int y, int idx, ThreadLocalRandom rng) {
        markUpdated(idx);

        int below = y + 1;
        if (below < height && materials[idx + width] == AIR) {
            swapFast(idx, idx + width);
            return;
        }

        if (rng.nextInt(10) == 0) {
            int dx = rng.nextInt(3) - 1;
            int dy = rng.nextInt(3) - 1;
            if (dx != 0 || dy != 0) {
                int nx = x + dx;
                int ny = y + dy;
                if (nx >= 0 && nx < width && ny >= 0 && ny < height) {
                    int nidx = ny * width + nx;
                    byte nmat = materials[nidx];
                    if (canInfect(nmat)) {
                        setMaterialFast(nidx, VIRUS);
                        return;
                    }
                }
            }
        }

        if (rng.nextInt(100) == 0) {
            setMaterialFast(idx, AIR);
        }
    }

    private boolean canInfect(byte mat) {
        if (mat == AIR || mat == VIRUS) return false;
        if (mat == FIRE || mat == LAVA || mat == ACID) return false;
        if (mat == VOID || mat == CLONE) return false;
        if (Material.values()[mat & 0xFF].isTool()) return false;
        return STATES[mat & 0xFF] != STATE_GAS;
    }

    private void updateFaucetFast(int x, int y, int idx, ThreadLocalRandom rng) {
        markUpdated(idx);

        if (rng.nextInt(10) < 3) {
            int below = y + 1;
            if (below < height && materials[idx + width] == AIR) {
                setMaterialFast(idx + width, WATER);
            }
        }
    }

    private void updateDrain(int x, int y, int idx) {
        markUpdated(idx);

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue;
                int nx = x + dx;
                int ny = y + dy;
                if (nx >= 0 && nx < width && ny >= 0 && ny < height) {
                    int nidx = ny * width + nx;
                    byte nmat = materials[nidx];
                    if (nmat != AIR && nmat != DRAIN && nmat != FAUCET && !Material.values()[nmat & 0xFF].isTool()) {
                        setMaterialFast(nidx, AIR);
                    }
                }
            }
        }
    }

    private boolean hasNeighborMat(int x, int y, byte targetMat) {
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue;
                int nx = x + dx;
                int ny = y + dy;
                if (nx >= 0 && nx < width && ny >= 0 && ny < height) {
                    if (materials[ny * width + nx] == targetMat) return true;
                }
            }
        }
        return false;
    }

    private void updateFireFast(int x, int y, int idx, byte mat, ThreadLocalRandom rng) {
        short life = lifetimes[idx];
        if (life > 0) {
            lifetimes[idx] = (short)(life - 1);
            if (lifetimes[idx] <= 0) {
                setMaterialFast(idx, SMOKE);
                lifetimes[idx] = 60;
                return;
            }
        }

        if (rng.nextInt(10) == 0) {
            int i = rng.nextInt(8);
            int nx = x + NEIGHBOR_DX[i];
            int ny = y + NEIGHBOR_DY[i];

            if (nx >= 0 && nx < width && ny >= 0 && ny < height) {
                int nidx = ny * width + nx;
                byte nmat = materials[nidx];

                if (nmat != AIR && FLAMMABLES[nmat & 0xFF]) {
                    setMaterialFast(nidx, FIRE);
                    lifetimes[nidx] = (short)(20 + rng.nextInt(20));
                }
            }
        }

        int above = y - 1;
        if (above >= 0 && materials[idx - width] == AIR) {
            swapFast(idx, idx - width);
        }
    }

    private boolean canDisplace(byte movingDensity, byte targetMat) {
        if (targetMat == AIR) return true;
        byte targetState = STATES[targetMat & 0xFF];
        if (targetState == STATE_SOLID) return false;
        return movingDensity > DENSITIES[targetMat & 0xFF];
    }

    private boolean canRise(byte movingDensity, byte targetMat) {
        if (targetMat == AIR) return true;
        byte targetState = STATES[targetMat & 0xFF];
        if (targetState == STATE_SOLID) return false;
        return movingDensity < DENSITIES[targetMat & 0xFF];
    }

    private void swapFast(int idx1, int idx2) {
        byte tempMat = materials[idx1];
        int tempColor = colors[idx1];
        short tempLife = lifetimes[idx1];

        materials[idx1] = materials[idx2];
        colors[idx1] = colors[idx2];
        lifetimes[idx1] = lifetimes[idx2];

        materials[idx2] = tempMat;
        colors[idx2] = tempColor;
        lifetimes[idx2] = tempLife;

        markUpdated(idx1);
        markUpdated(idx2);
    }

    private void setMaterialFast(int idx, byte mat) {
        materials[idx] = mat;
        colors[idx] = varyColor(BASE_COLORS[mat & 0xFF]);
        lifetimes[idx] = DEFAULT_LIFETIMES[mat & 0xFF];
    }

    private void processReactionsFast(int x, int y, int idx, byte mat, ThreadLocalRandom rng) {
        float heat = HEAT_LEVELS[mat & 0xFF];

        for (int i = 0; i < 8; i++) {
            int nx = x + NEIGHBOR_DX[i];
            int ny = y + NEIGHBOR_DY[i];

            if (nx < 0 || nx >= width || ny < 0 || ny >= height) continue;

            int nidx = ny * width + nx;
            byte nmat = materials[nidx];
            if (nmat == AIR) continue;

            byte reaction = REACTIONS[mat & 0xFF][nmat & 0xFF];
            if (reaction > 0) {
                applyReactionFast(reaction, idx, nidx, rng);
                return;
            }

            if (heat > 0 && tryHeatReactionFast(idx, nidx, nmat, heat, rng)) {
                return;
            }
        }
    }

    private void applyReactionFast(byte reaction, int idx1, int idx2, ThreadLocalRandom rng) {
        switch (reaction) {
            case 1 -> { setMaterialFast(idx2, STONE); setMaterialFast(idx1, STEAM); lifetimes[idx1] = 100; }
            case 2 -> { setMaterialFast(idx1, STONE); setMaterialFast(idx2, STEAM); lifetimes[idx2] = 100; }
            case 3 -> { if (rng.nextInt(10) == 0) setMaterialFast(idx2, WATER); }
            case 4 -> { if (rng.nextInt(5) == 0) { setMaterialFast(idx2, AIR); if (rng.nextInt(3) == 0) { setMaterialFast(idx1, SMOKE); lifetimes[idx1] = 60; } } }
            case 5 -> { if (rng.nextInt(20) == 0) { setMaterialFast(idx2, AIR); setMaterialFast(idx1, SMOKE); lifetimes[idx1] = 60; } }
            case 6 -> { if (rng.nextInt(7) == 0) setMaterialFast(idx2, AIR); }
            case 7 -> { setMaterialFast(idx2, WATER); if (rng.nextInt(10) < 7) setMaterialFast(idx1, STONE); }
            case 8 -> { if (rng.nextInt(10) == 0) setMaterialFast(idx2, GLASS); }
            case 9 -> { setMaterialFast(idx2, STEAM); lifetimes[idx2] = 100; }
            case 10 -> { if (rng.nextInt(10) == 0) setMaterialFast(idx2, MUD); }
            case 11 -> { if (rng.nextInt(200) == 0) setMaterialFast(idx2, RUST); }
            case 12 -> { if (rng.nextInt(5) == 0) setMaterialFast(idx2, CONCRETE); }
            case 13 -> { if (rng.nextInt(3) == 0) setMaterialFast(idx2, AIR); }
            case 14 -> setMaterialFast(idx2, AIR);
            case 15 -> setMaterialFast(idx2, WATER);
            case 16 -> { if (rng.nextInt(20) == 0) setMaterialFast(idx2, WATER); }
        }
    }

    private boolean tryHeatReactionFast(int srcIdx, int tgtIdx, byte tgtMat, float heat, ThreadLocalRandom rng) {
        if (tgtMat == GUNPOWDER && rng.nextFloat() < heat * 0.3f) {
            explodeFast(tgtIdx % width, tgtIdx / width, 5, rng);
            return true;
        }

        if (tgtMat == NITRO && rng.nextFloat() < heat * 0.5f) {
            explodeFast(tgtIdx % width, tgtIdx / width, 10, rng);
            return true;
        }

        byte heatsTo = HEATS_TO[tgtMat & 0xFF];
        if (heatsTo >= 0 && rng.nextFloat() < heat * TRANSFORM_RESIST[tgtMat & 0xFF]) {
            setMaterialFast(tgtIdx, heatsTo);
            return true;
        }

        return false;
    }

    private void explodeFast(int cx, int cy, int baseRadius, ThreadLocalRandom rng) {
        int radius = baseRadius + rng.nextInt(3);
        int r2 = radius * radius;

        int minX = Math.max(0, cx - radius);
        int maxX = Math.min(width - 1, cx + radius);
        int minY = Math.max(0, cy - radius);
        int maxY = Math.min(height - 1, cy + radius);

        for (int y = minY; y <= maxY; y++) {
            int dy = y - cy;
            int dy2 = dy * dy;
            int rowStart = y * width;

            for (int x = minX; x <= maxX; x++) {
                int dx = x - cx;
                if (dx * dx + dy2 <= r2) {
                    int idx = rowStart + x;
                    byte mat = materials[idx];
                    if (mat != STONE && mat != METAL) {
                        if (rng.nextInt(10) < 7) {
                            setMaterialFast(idx, FIRE);
                            lifetimes[idx] = (short)(20 + rng.nextInt(20));
                        } else {
                            setMaterialFast(idx, SMOKE);
                            lifetimes[idx] = 60;
                        }
                    }
                }
            }
        }
    }

    private int varyColor(int baseColor) {
        int a = (baseColor >> 24) & 0xFF;
        int r = (baseColor >> 16) & 0xFF;
        int g = (baseColor >> 8) & 0xFF;
        int b = baseColor & 0xFF;

        int v = ThreadLocalRandom.current().nextInt(21) - 10;
        r = Math.max(0, Math.min(255, r + v));
        g = Math.max(0, Math.min(255, g + v));
        b = Math.max(0, Math.min(255, b + v));

        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    public void drawBrush(int centerX, int centerY, int radius, Material material) {
        byte matByte = (byte) material.ordinal();
        int r2 = radius * radius;

        int minX = Math.max(0, centerX - radius);
        int maxX = Math.min(width - 1, centerX + radius);
        int minY = Math.max(0, centerY - radius);
        int maxY = Math.min(height - 1, centerY + radius);

        ThreadLocalRandom rng = ThreadLocalRandom.current();

        for (int y = minY; y <= maxY; y++) {
            int dy = y - centerY;
            int dy2 = dy * dy;
            int rowStart = y * width;

            for (int x = minX; x <= maxX; x++) {
                int dx = x - centerX;
                if (dx * dx + dy2 <= r2) {
                    int idx = rowStart + x;

                    if (material.isTool()) {
                        applyTool(idx, material, x, y);
                    } else if (matByte == AIR || materials[idx] == AIR) {
                        if (rng.nextFloat() < 0.7f) {
                            setMaterialFast(idx, matByte);
                        }
                    }
                }
            }
        }
    }

    private void applyTool(int idx, Material tool, int x, int y) {
        byte mat = materials[idx];
        if (mat == AIR) return;

        ThreadLocalRandom rng = ThreadLocalRandom.current();

        if (tool == Material.HEAT_TOOL) {
            byte heatsTo = HEATS_TO[mat & 0xFF];
            if (heatsTo >= 0 && rng.nextFloat() < TRANSFORM_RESIST[mat & 0xFF]) {
                setMaterialFast(idx, heatsTo);
            }
        } else if (tool == Material.COLD_TOOL) {
            byte coolsTo = COOLS_TO[mat & 0xFF];
            if (coolsTo >= 0 && rng.nextFloat() < TRANSFORM_RESIST[mat & 0xFF]) {
                setMaterialFast(idx, coolsTo);
            }
        } else if (tool == Material.SPARK_TOOL) {
            if (FLAMMABLES[mat & 0xFF]) {
                setMaterialFast(idx, FIRE);
                lifetimes[idx] = 30;
            }
        } else if (tool == Material.WIND_RIGHT_TOOL) {
            applyWind(idx, x, y, 1);
        } else if (tool == Material.WIND_LEFT_TOOL) {
            applyWind(idx, x, y, -1);
        }
    }

    private void applyWind(int idx, int x, int y, int dir) {
        byte mat = materials[idx];
        byte state = STATES[mat & 0xFF];
        if (state == STATE_SOLID) return;

        int nx = x + dir;
        if (nx >= 0 && nx < width) {
            int nidx = idx + dir;
            if (materials[nidx] == AIR) {
                swapFast(idx, nidx);
            }
        }
    }

    public void clear() {
        int airColor = BASE_COLORS[AIR];
        for (int i = 0; i < size; i++) {
            materials[i] = AIR;
            colors[i] = airColor;
            lifetimes[i] = 0;
        }
    }

    public void writeToPixelArray(int[] pixels) {
        System.arraycopy(colors, 0, pixels, 0, Math.min(size, pixels.length));
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }

    public Pixel getPixel(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) return null;
        int idx = y * width + x;
        Pixel p = new Pixel();
        p.material = Material.values()[materials[idx] & 0xFF];
        p.color = colors[idx];
        p.lifetime = lifetimes[idx];
        return p;
    }

    public void setPixel(int x, int y, Material material) {
        if (x < 0 || x >= width || y < 0 || y >= height) return;
        int idx = y * width + x;
        setMaterialFast(idx, (byte) material.ordinal());
    }

    public void swap(int x1, int y1, int x2, int y2) {
        if (x1 < 0 || x1 >= width || y1 < 0 || y1 >= height) return;
        if (x2 < 0 || x2 >= width || y2 < 0 || y2 >= height) return;
        swapFast(y1 * width + x1, y2 * width + x2);
    }

    public boolean inBounds(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }

    public byte getMaterialAt(int idx) { return materials[idx]; }
    public int getColorAt(int idx) { return colors[idx]; }
    public byte[] getMaterials() { return materials; }
    public int[] getColors() { return colors; }
    public short[] getLifetimes() { return lifetimes; }
}
