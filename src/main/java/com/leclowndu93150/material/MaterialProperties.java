package com.leclowndu93150.material;

public class MaterialProperties {
    public final int density;
    public final MaterialState state;
    public final int baseColor;
    public final boolean flammable;
    public final int lifetime;
    public final int dispersion;
    public final boolean conductive;
    public final float heatLevel;
    public final boolean tool;
    public final boolean spawner;

    private MaterialProperties(Builder builder) {
        this.density = builder.density;
        this.state = builder.state;
        this.baseColor = builder.baseColor;
        this.flammable = builder.flammable;
        this.lifetime = builder.lifetime;
        this.dispersion = builder.dispersion;
        this.conductive = builder.conductive;
        this.heatLevel = builder.heatLevel;
        this.tool = builder.tool;
        this.spawner = builder.spawner;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private int density = 100;
        private MaterialState state = MaterialState.SOLID;
        private int baseColor = 0xFF888888;
        private boolean flammable = false;
        private int lifetime = -1;
        private int dispersion = 1;
        private boolean conductive = false;
        private float heatLevel = 0f;
        private boolean tool = false;
        private boolean spawner = false;

        public Builder density(int density) {
            this.density = density;
            return this;
        }

        public Builder state(MaterialState state) {
            this.state = state;
            return this;
        }

        public Builder baseColor(int baseColor) {
            this.baseColor = baseColor;
            return this;
        }

        public Builder flammable(boolean flammable) {
            this.flammable = flammable;
            return this;
        }

        public Builder lifetime(int lifetime) {
            this.lifetime = lifetime;
            return this;
        }

        public Builder dispersion(int dispersion) {
            this.dispersion = dispersion;
            return this;
        }

        public Builder conductive(boolean conductive) {
            this.conductive = conductive;
            return this;
        }

        public Builder heatLevel(float heatLevel) {
            this.heatLevel = heatLevel;
            return this;
        }

        public Builder tool(boolean tool) {
            this.tool = tool;
            return this;
        }

        public Builder spawner(boolean spawner) {
            this.spawner = spawner;
            return this;
        }

        public MaterialProperties build() {
            return new MaterialProperties(this);
        }
    }
}
