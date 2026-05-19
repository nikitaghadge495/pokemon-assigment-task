package com.pokedex.model;

public class PokemonSummary {

    private String name;
    private int id;
    private String sprite;

    public PokemonSummary() {}

    public PokemonSummary(String name, int id, String sprite) {
        this.name = name;
        this.id = id;
        this.sprite = sprite;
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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String name;
        private int id;
        private String sprite;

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

        public PokemonSummary build() {
            return new PokemonSummary(name, id, sprite);
        }
    }
}
