package com.pokedex.model;

public class StatDTO {

    private String name;
    private int baseStat;

    public StatDTO() {}

    public StatDTO(String name, int baseStat) {
        this.name = name;
        this.baseStat = baseStat;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBaseStat() {
        return baseStat;
    }

    public void setBaseStat(int baseStat) {
        this.baseStat = baseStat;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String name;
        private int baseStat;

        private Builder() {}

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder baseStat(int baseStat) {
            this.baseStat = baseStat;
            return this;
        }

        public StatDTO build() {
            return new StatDTO(name, baseStat);
        }
    }
}
