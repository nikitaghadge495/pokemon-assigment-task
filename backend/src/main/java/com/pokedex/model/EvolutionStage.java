package com.pokedex.model;

public class EvolutionStage {

    private String name;
    private int id;
    private String sprite;
    private String minLevel;

    public EvolutionStage() {}

    public EvolutionStage(String name, int id, String sprite, String minLevel) {
        this.name = name;
        this.id = id;
        this.sprite = sprite;
        this.minLevel = minLevel;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSprite() {
        return sprite;
    }

    public void setSprite(String sprite) {
        this.sprite = sprite;
    }

    public String getMinLevel() {
        return minLevel;
    }

    public void setMinLevel(String minLevel) {
        this.minLevel = minLevel;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String name;
        private int id;
        private String sprite;
        private String minLevel;

        private Builder() {}

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder sprite(String sprite) {
            this.sprite = sprite;
            return this;
        }

        public Builder minLevel(String minLevel) {
            this.minLevel = minLevel;
            return this;
        }

        public EvolutionStage build() {
            return new EvolutionStage(name, id, sprite, minLevel);
        }
    }
}
