package com.pokedex.model;

import java.util.List;

public class PokemonResponse {

    private int id;
    private String name;
    private int height;
    private int weight;
    private int baseExperience;
    private List<String> types;
    private List<AbilityDTO> abilities;
    private List<StatDTO> stats;
    private String spriteDefault;
    private String spriteShiny;
    private String spriteOfficial;
    private String description;
    private List<String> moves;
    private List<String> weaknesses;
    private String genus;

    public PokemonResponse() {}

    public PokemonResponse(
            int id,
            String name,
            int height,
            int weight,
            int baseExperience,
            List<String> types,
            List<AbilityDTO> abilities,
            List<StatDTO> stats,
            String spriteDefault,
            String spriteShiny,
            String spriteOfficial,
            String description,
            List<String> moves,
            List<String> weaknesses,
            String genus) {
        this.id = id;
        this.name = name;
        this.height = height;
        this.weight = weight;
        this.baseExperience = baseExperience;
        this.types = types;
        this.abilities = abilities;
        this.stats = stats;
        this.spriteDefault = spriteDefault;
        this.spriteShiny = spriteShiny;
        this.spriteOfficial = spriteOfficial;
        this.description = description;
        this.moves = moves;
        this.weaknesses = weaknesses;
        this.genus = genus;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public int getBaseExperience() {
        return baseExperience;
    }

    public void setBaseExperience(int baseExperience) {
        this.baseExperience = baseExperience;
    }

    public List<String> getTypes() {
        return types;
    }

    public void setTypes(List<String> types) {
        this.types = types;
    }

    public List<AbilityDTO> getAbilities() {
        return abilities;
    }

    public void setAbilities(List<AbilityDTO> abilities) {
        this.abilities = abilities;
    }

    public List<StatDTO> getStats() {
        return stats;
    }

    public void setStats(List<StatDTO> stats) {
        this.stats = stats;
    }

    public String getSpriteDefault() {
        return spriteDefault;
    }

    public void setSpriteDefault(String spriteDefault) {
        this.spriteDefault = spriteDefault;
    }

    public String getSpriteShiny() {
        return spriteShiny;
    }

    public void setSpriteShiny(String spriteShiny) {
        this.spriteShiny = spriteShiny;
    }

    public String getSpriteOfficial() {
        return spriteOfficial;
    }

    public void setSpriteOfficial(String spriteOfficial) {
        this.spriteOfficial = spriteOfficial;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getMoves() {
        return moves;
    }

    public void setMoves(List<String> moves) {
        this.moves = moves;
    }

    public List<String> getWeaknesses() {
        return weaknesses;
    }

    public void setWeaknesses(List<String> weaknesses) {
        this.weaknesses = weaknesses;
    }

    public String getGenus() {
        return genus;
    }

    public void setGenus(String genus) {
        this.genus = genus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private int id;
        private String name;
        private int height;
        private int weight;
        private int baseExperience;
        private List<String> types;
        private List<AbilityDTO> abilities;
        private List<StatDTO> stats;
        private String spriteDefault;
        private String spriteShiny;
        private String spriteOfficial;
        private String description;
        private List<String> moves;
        private List<String> weaknesses;
        private String genus;

        private Builder() {}

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder height(int height) {
            this.height = height;
            return this;
        }

        public Builder weight(int weight) {
            this.weight = weight;
            return this;
        }

        public Builder baseExperience(int baseExperience) {
            this.baseExperience = baseExperience;
            return this;
        }

        public Builder types(List<String> types) {
            this.types = types;
            return this;
        }

        public Builder abilities(List<AbilityDTO> abilities) {
            this.abilities = abilities;
            return this;
        }

        public Builder stats(List<StatDTO> stats) {
            this.stats = stats;
            return this;
        }

        public Builder spriteDefault(String spriteDefault) {
            this.spriteDefault = spriteDefault;
            return this;
        }

        public Builder spriteShiny(String spriteShiny) {
            this.spriteShiny = spriteShiny;
            return this;
        }

        public Builder spriteOfficial(String spriteOfficial) {
            this.spriteOfficial = spriteOfficial;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder moves(List<String> moves) {
            this.moves = moves;
            return this;
        }

        public Builder weaknesses(List<String> weaknesses) {
            this.weaknesses = weaknesses;
            return this;
        }

        public Builder genus(String genus) {
            this.genus = genus;
            return this;
        }

        public PokemonResponse build() {
            return new PokemonResponse(
                    id,
                    name,
                    height,
                    weight,
                    baseExperience,
                    types,
                    abilities,
                    stats,
                    spriteDefault,
                    spriteShiny,
                    spriteOfficial,
                    description,
                    moves,
                    weaknesses,
                    genus);
        }
    }
}
