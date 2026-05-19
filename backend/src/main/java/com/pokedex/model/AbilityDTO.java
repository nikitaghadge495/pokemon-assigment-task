package com.pokedex.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AbilityDTO {

    private String name;

    @JsonProperty("isHidden")
    private boolean hidden;

    public AbilityDTO() {}

    public AbilityDTO(String name, boolean hidden) {
        this.name = name;
        this.hidden = hidden;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isHidden() {
        return hidden;
    }

    public void setHidden(boolean hidden) {
        this.hidden = hidden;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String name;
        private boolean hidden;

        private Builder() {}

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder hidden(boolean hidden) {
            this.hidden = hidden;
            return this;
        }

        public AbilityDTO build() {
            return new AbilityDTO(name, hidden);
        }
    }
}
