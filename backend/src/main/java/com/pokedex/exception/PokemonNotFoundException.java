package com.pokedex.exception;

public class PokemonNotFoundException extends RuntimeException {

    private final String resource;

    public PokemonNotFoundException(String resource) {
        super("Pokemon '" + resource + "' not found");
        this.resource = resource;
    }

    public String getResource() {
        return resource;
    }
}
