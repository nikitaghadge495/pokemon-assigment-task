package com.pokedex.controller;

import com.pokedex.cache.CacheConfig;
import com.pokedex.cache.CacheStatsService;
import com.pokedex.model.EvolutionChainDTO;
import com.pokedex.model.PokemonResponse;
import com.pokedex.service.PokemonService;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pokemon")
public class PokemonController {

    private final PokemonService pokemonService;
    private final CacheStatsService cacheStatsService;

    public PokemonController(PokemonService pokemonService, CacheStatsService cacheStatsService) {
        this.pokemonService = pokemonService;
        this.cacheStatsService = cacheStatsService;
    }

    @GetMapping
    public List<String> searchPokemon(@RequestParam(required = false) String search) {
        return pokemonService.searchPokemon(search);
    }

    @GetMapping("/random")
    public PokemonResponse getRandomPokemon(HttpServletResponse response) {
        PokemonResponse pokemon = pokemonService.getRandomPokemon();
        response.setHeader("X-Cache", "MISS");
        return pokemon;
    }

    @GetMapping("/{name}/evolution")
    public EvolutionChainDTO getEvolution(
            @PathVariable String name,
            HttpServletResponse response) {
        String key = name.trim().toLowerCase();
        boolean hit = cacheStatsService.isCached(CacheConfig.EVOLUTION_CACHE, key);
        EvolutionChainDTO chain = pokemonService.getEvolutionChain(name);
        response.setHeader("X-Cache", hit ? "HIT" : "MISS");
        return chain;
    }

    @GetMapping("/{nameOrId}")
    public PokemonResponse getPokemon(
            @PathVariable String nameOrId,
            HttpServletResponse response) {
        String key = nameOrId.trim().toLowerCase();
        boolean hit = cacheStatsService.isCached(CacheConfig.POKEMON_CACHE, key);
        PokemonResponse pokemon = pokemonService.getPokemon(nameOrId);
        response.setHeader("X-Cache", hit ? "HIT" : "MISS");
        return pokemon;
    }
}
