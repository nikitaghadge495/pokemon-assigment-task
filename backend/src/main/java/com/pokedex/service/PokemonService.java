package com.pokedex.service;

import com.pokedex.cache.CacheConfig;
import com.pokedex.client.PokeApiClient;
import com.pokedex.model.EvolutionChainDTO;
import com.pokedex.model.PokemonResponse;
import com.pokedex.util.PokemonMapper;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class PokemonService {

    private static final Logger log = LoggerFactory.getLogger(PokemonService.class);

    private final PokeApiClient pokeApiClient;
    private final PokemonMapper pokemonMapper;

    public PokemonService(PokeApiClient pokeApiClient, PokemonMapper pokemonMapper) {
        this.pokeApiClient = pokeApiClient;
        this.pokemonMapper = pokemonMapper;
    }

    /**
     * Fetches a Pokémon by name or ID, combining species and battle data in parallel.
     *
     * @param nameOrId Pokémon name or numeric ID
     * @return mapped Pokémon response DTO
     */
    @Cacheable(value = CacheConfig.POKEMON_CACHE, key = "#nameOrId.toLowerCase()")
    public PokemonResponse getPokemon(String nameOrId) {
        String normalized = nameOrId.trim().toLowerCase();
        log.debug("Fetching pokemon: {}", normalized);

        CompletableFuture<Map<String, Object>> pokemonFuture =
                CompletableFuture.supplyAsync(() -> pokeApiClient.fetchPokemon(normalized));
        CompletableFuture<Map<String, Object>> speciesFuture =
                CompletableFuture.supplyAsync(() -> pokeApiClient.fetchSpecies(normalized));

        CompletableFuture.allOf(pokemonFuture, speciesFuture).join();

        return pokemonMapper.toPokemonResponse(pokemonFuture.join(), speciesFuture.join());
    }

    /**
     * Returns all Pokémon names sorted alphabetically.
     *
     * @return sorted list of Pokémon names
     */
    @Cacheable(value = CacheConfig.POKEMON_LIST_CACHE, key = "'allNames'")
    public List<String> getAllPokemonNames() {
        log.debug("Fetching all pokemon names");
        return pokeApiClient.fetchAllPokemonNames().stream()
                .sorted(Comparator.naturalOrder())
                .collect(Collectors.toList());
    }

    /**
     * Searches Pokémon names by case-insensitive substring match.
     *
     * @param query optional search query
     * @return matching Pokémon names
     */
    public List<String> searchPokemon(String query) {
        List<String> allNames = getAllPokemonNames();
        if (query == null || query.isBlank()) {
            return allNames;
        }
        String normalized = query.trim().toLowerCase();
        return allNames.stream()
                .filter(name -> name.contains(normalized))
                .collect(Collectors.toList());
    }

    /**
     * Builds the evolution chain for a Pokémon, including branching evolutions.
     *
     * @param pokemonName Pokémon name
     * @return evolution chain DTO
     */
    @Cacheable(value = CacheConfig.EVOLUTION_CACHE, key = "#pokemonName.toLowerCase()")
    public EvolutionChainDTO getEvolutionChain(String pokemonName) {
        String normalized = pokemonName.trim().toLowerCase();
        log.debug("Fetching evolution chain for: {}", normalized);

        Map<String, Object> species = pokeApiClient.fetchSpecies(normalized);
        @SuppressWarnings("unchecked")
        Map<String, Object> evolutionChainRef = (Map<String, Object>) species.get("evolution_chain");

        if (evolutionChainRef == null || evolutionChainRef.get("url") == null) {
            return EvolutionChainDTO.builder().stages(List.of()).build();
        }

        String chainUrl = (String) evolutionChainRef.get("url");
        Map<String, Object> chainData = pokeApiClient.fetchEvolutionChain(chainUrl);
        return pokemonMapper.toEvolutionChain(chainData);
    }

    /**
     * Returns a random Pokémon by ID between 1 and 1010.
     *
     * @return random Pokémon response
     */
    public PokemonResponse getRandomPokemon() {
        int randomId = (int) (Math.random() * 1010) + 1;
        log.debug("Fetching random pokemon id: {}", randomId);
        return getPokemon(String.valueOf(randomId));
    }
}
