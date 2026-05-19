package com.pokedex.client;

import com.pokedex.exception.PokemonNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Component
public class PokeApiClient {

    private static final Logger log = LoggerFactory.getLogger(PokeApiClient.class);

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public PokeApiClient(RestTemplate restTemplate, @Value("${pokeapi.base-url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public Map<String, Object> fetchPokemon(String nameOrId) {
        return getMap("/pokemon/" + sanitize(nameOrId), nameOrId);
    }

    public Map<String, Object> fetchSpecies(String nameOrId) {
        return getMap("/pokemon-species/" + sanitize(nameOrId), nameOrId);
    }

    public Map<String, Object> fetchEvolutionChain(String url) {
        try {
            return restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<Map<String, Object>>() {})
                    .getBody();
        } catch (HttpClientErrorException.NotFound e) {
            throw new PokemonNotFoundException(url);
        } catch (HttpClientErrorException e) {
            log.error("PokeAPI client error for evolution chain {}: {}", url, e.getMessage());
            throw e;
        } catch (RestClientException e) {
            log.error("PokeAPI request failed for evolution chain {}: {}", url, e.getMessage());
            throw e;
        }
    }

    public Map<String, Object> fetchType(String typeName) {
        return getMap("/type/" + sanitize(typeName), typeName);
    }

    @SuppressWarnings("unchecked")
    public List<String> fetchAllPokemonNames() {
        try {
            Map<String, Object> response = restTemplate.exchange(
                    baseUrl + "/pokemon?limit=1500&offset=0",
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<Map<String, Object>>() {})
                    .getBody();

            if (response == null || !response.containsKey("results")) {
                return List.of();
            }

            List<Map<String, Object>> results = (List<Map<String, Object>>) response.get("results");
            List<String> names = new ArrayList<>();
            for (Map<String, Object> entry : results) {
                names.add((String) entry.get("name"));
            }
            return names;
        } catch (RestClientException e) {
            log.error("Failed to fetch pokemon list: {}", e.getMessage());
            throw e;
        }
    }

    private Map<String, Object> getMap(String path, String resource) {
        try {
            Map<String, Object> body = restTemplate.exchange(
                    baseUrl + path,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<Map<String, Object>>() {})
                    .getBody();
            if (body == null) {
                throw new PokemonNotFoundException(resource);
            }
            return body;
        } catch (HttpClientErrorException.NotFound e) {
            throw new PokemonNotFoundException(resource);
        } catch (HttpClientErrorException e) {
            log.error("PokeAPI client error for {}: {}", path, e.getMessage());
            throw e;
        } catch (RestClientException e) {
            log.error("PokeAPI request failed for {}: {}", path, e.getMessage());
            throw e;
        }
    }

    private String sanitize(String nameOrId) {
        return nameOrId.trim().toLowerCase();
    }
}
