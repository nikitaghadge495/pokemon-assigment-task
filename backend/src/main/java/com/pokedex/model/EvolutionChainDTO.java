package com.pokedex.model;

import java.util.List;

public class EvolutionChainDTO {

    private List<EvolutionStage> stages;

    public EvolutionChainDTO() {}

    public EvolutionChainDTO(List<EvolutionStage> stages) {
        this.stages = stages;
    }

    public List<EvolutionStage> getStages() {
        return stages;
    }

    public void setStages(List<EvolutionStage> stages) {
        this.stages = stages;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private List<EvolutionStage> stages;

        private Builder() {}

        public Builder stages(List<EvolutionStage> stages) {
            this.stages = stages;
            return this;
        }

        public EvolutionChainDTO build() {
            return new EvolutionChainDTO(stages);
        }
    }
}
