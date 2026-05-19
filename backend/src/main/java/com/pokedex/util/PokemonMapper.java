package com.pokedex.util;

import com.pokedex.client.PokeApiClient;
import com.pokedex.model.AbilityDTO;
import com.pokedex.model.EvolutionChainDTO;
import com.pokedex.model.EvolutionStage;
import com.pokedex.model.PokemonResponse;
import com.pokedex.model.StatDTO;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.stereotype.Component;

@Component
public class PokemonMapper {

    private static final Pattern SPECIES_ID_PATTERN = Pattern.compile("/pokemon-species/(\\d+)/");
    private static final String SPRITE_URL = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/%d.png";

    private final PokeApiClient pokeApiClient;

    public PokemonMapper(PokeApiClient pokeApiClient) {
        this.pokeApiClient = pokeApiClient;
    }

    @SuppressWarnings("unchecked")
    public PokemonResponse toPokemonResponse(Map<String, Object> pokemon, Map<String, Object> species) {
        int id = ((Number) pokemon.get("id")).intValue();
        String name = (String) pokemon.get("name");

        List<String> types = new ArrayList<>();
        for (Map<String, Object> typeEntry : (List<Map<String, Object>>) pokemon.get("types")) {
            Map<String, Object> type = (Map<String, Object>) typeEntry.get("type");
            types.add((String) type.get("name"));
        }

        List<AbilityDTO> abilities = new ArrayList<>();
        for (Map<String, Object> abilityEntry : (List<Map<String, Object>>) pokemon.get("abilities")) {
            Map<String, Object> ability = (Map<String, Object>) abilityEntry.get("ability");
            abilities.add(AbilityDTO.builder()
                    .name(formatName((String) ability.get("name")))
                    .hidden(Boolean.TRUE.equals(abilityEntry.get("is_hidden")))
                    .build());
        }

        List<StatDTO> stats = new ArrayList<>();
        for (Map<String, Object> statEntry : (List<Map<String, Object>>) pokemon.get("stats")) {
            Map<String, Object> stat = (Map<String, Object>) statEntry.get("stat");
            stats.add(StatDTO.builder()
                    .name(formatName((String) stat.get("name")))
                    .baseStat(((Number) statEntry.get("base_stat")).intValue())
                    .build());
        }

        Map<String, Object> sprites = (Map<String, Object>) pokemon.get("sprites");
        Map<String, Object> other = sprites != null ? (Map<String, Object>) sprites.get("other") : null;
        Map<String, Object> officialArtwork = other != null
                ? (Map<String, Object>) other.get("official-artwork")
                : null;

        String spriteDefault = sprites != null ? (String) sprites.get("front_default") : null;
        String spriteShiny = sprites != null ? (String) sprites.get("front_shiny") : null;
        String spriteOfficial = officialArtwork != null ? (String) officialArtwork.get("front_default") : spriteDefault;

        List<String> moves = new ArrayList<>();
        List<Map<String, Object>> moveList = (List<Map<String, Object>>) pokemon.get("moves");
        int limit = Math.min(10, moveList.size());
        for (int i = 0; i < limit; i++) {
            Map<String, Object> move = (Map<String, Object>) moveList.get(i).get("move");
            moves.add(formatName((String) move.get("name")));
        }

        return PokemonResponse.builder()
                .id(id)
                .name(formatName(name))
                .height(((Number) pokemon.get("height")).intValue())
                .weight(((Number) pokemon.get("weight")).intValue())
                .baseExperience(pokemon.get("base_experience") != null
                        ? ((Number) pokemon.get("base_experience")).intValue()
                        : 0)
                .types(types)
                .abilities(abilities)
                .stats(stats)
                .spriteDefault(spriteDefault)
                .spriteShiny(spriteShiny)
                .spriteOfficial(spriteOfficial)
                .description(extractEnglishFlavorText(species))
                .moves(moves)
                .weaknesses(computeWeaknesses(types))
                .genus(extractEnglishGenus(species))
                .build();
    }

    @SuppressWarnings("unchecked")
    public EvolutionChainDTO toEvolutionChain(Map<String, Object> chainResponse) {
        Map<String, Object> chain = (Map<String, Object>) chainResponse.get("chain");
        List<EvolutionStage> stages = new ArrayList<>();
        collectEvolutionStages(chain, stages);
        return EvolutionChainDTO.builder().stages(stages).build();
    }

    @SuppressWarnings("unchecked")
    private void collectEvolutionStages(Map<String, Object> link, List<EvolutionStage> stages) {
        Map<String, Object> species = (Map<String, Object>) link.get("species");
        String name = (String) species.get("name");
        int id = extractIdFromUrl((String) species.get("url"));

        String minLevel = null;
        List<Map<String, Object>> details = (List<Map<String, Object>>) link.get("evolution_details");
        if (details != null && !details.isEmpty()) {
            Object level = details.get(0).get("min_level");
            if (level != null) {
                minLevel = String.valueOf(level);
            }
        }

        stages.add(EvolutionStage.builder()
                .name(formatName(name))
                .id(id)
                .sprite(String.format(SPRITE_URL, id))
                .minLevel(minLevel)
                .build());

        List<Map<String, Object>> evolvesTo = (List<Map<String, Object>>) link.get("evolves_to");
        if (evolvesTo != null) {
            for (Map<String, Object> child : evolvesTo) {
                collectEvolutionStages(child, stages);
            }
        }
    }

    @SuppressWarnings("unchecked")
    private List<String> computeWeaknesses(List<String> types) {
        Set<String> weaknesses = new LinkedHashSet<>();
        for (String type : types) {
            Map<String, Object> typeData = pokeApiClient.fetchType(type);
            Map<String, Object> damageRelations = (Map<String, Object>) typeData.get("damage_relations");
            List<Map<String, Object>> doubleDamageFrom =
                    (List<Map<String, Object>>) damageRelations.get("double_damage_from");
            for (Map<String, Object> weakType : doubleDamageFrom) {
                weaknesses.add(formatName((String) weakType.get("name")));
            }
        }
        return new ArrayList<>(weaknesses);
    }

    @SuppressWarnings("unchecked")
    private String extractEnglishFlavorText(Map<String, Object> species) {
        List<Map<String, Object>> entries = (List<Map<String, Object>>) species.get("flavor_text_entries");
        if (entries == null) {
            return "";
        }
        for (Map<String, Object> entry : entries) {
            Map<String, Object> language = (Map<String, Object>) entry.get("language");
            if ("en".equals(language.get("name"))) {
                return ((String) entry.get("flavor_text")).replace('\n', ' ').replace('\f', ' ').trim();
            }
        }
        return "";
    }

    @SuppressWarnings("unchecked")
    private String extractEnglishGenus(Map<String, Object> species) {
        List<Map<String, Object>> genera = (List<Map<String, Object>>) species.get("genera");
        if (genera == null) {
            return "";
        }
        for (Map<String, Object> genus : genera) {
            Map<String, Object> language = (Map<String, Object>) genus.get("language");
            if ("en".equals(language.get("name"))) {
                return (String) genus.get("genus");
            }
        }
        return "";
    }

    private int extractIdFromUrl(String url) {
        Matcher matcher = SPECIES_ID_PATTERN.matcher(url);
        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        Matcher pokemonMatcher = Pattern.compile("/pokemon/(\\d+)/").matcher(url);
        if (pokemonMatcher.find()) {
            return Integer.parseInt(pokemonMatcher.group(1));
        }
        return 0;
    }

    private String formatName(String name) {
        if (name == null) {
            return "";
        }
        String[] parts = name.split("-");
        StringBuilder sb = new StringBuilder();
        for (String part : parts) {
            if (!part.isEmpty()) {
                sb.append(Character.toUpperCase(part.charAt(0)))
                        .append(part.substring(1))
                        .append(' ');
            }
        }
        return sb.toString().trim();
    }
}
