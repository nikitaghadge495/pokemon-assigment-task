# Pokédex Search Engine

A full-stack Pokédex search application built as a professional interview assignment. The backend proxies and enriches data from [PokeAPI](https://pokeapi.co/), with Caffeine caching for performance. The React frontend delivers a polished, type-themed UI with animations and autocomplete search.

## Features

- Search Pokémon by name or ID with debounced autocomplete
- Detailed Pokémon card: stats, abilities, moves, weaknesses, evolution chain
- Normal / Shiny sprite toggle and official artwork
- Dynamic card theme based on primary type (18-type color map)
- Random Pokémon discovery
- Recently searched Pokémon (localStorage, last 5)
- Cache status indicator (`X-Cache: HIT` / `MISS`)
- Responsive layout for mobile and desktop

## Tech Stack

| Layer | Technologies |
|-------|-------------|
| Backend | Java 17, Spring Boot 3.4, Spring Web, Spring Cache, Caffeine 3.1.8, RestTemplate, Maven |
| Frontend | React 19, Vite 8, Tailwind CSS 4, Axios, Framer Motion |
| External API | [pokeapi.co/api/v2](https://pokeapi.co/api/v2/) |

## Architecture

```text
┌─────────────────┐     HTTP (JSON)      ┌──────────────────────┐
│  React + Vite   │ ◄──────────────────► │  Spring Boot REST    │
│  localhost:5173 │                      │  localhost:8080      │
└─────────────────┘                      └──────────┬───────────┘
                                                      │
                                           ┌──────────▼───────────┐
                                           │  Caffeine Cache        │
                                           │  pokemon / list / evo  │
                                           └──────────┬───────────┘
                                                      │
                                           ┌──────────▼───────────┐
                                           │  PokeAPI (REST)      │
                                           └──────────────────────┘
```

**Layers:** `PokemonController` → `PokemonService` (@Cacheable) → `PokeApiClient` (RestTemplate) → PokeAPI

**DTO mapping:** Raw `Map` responses are never exposed; `PokemonMapper` builds clean DTOs.

## Prerequisites

- Java 17+
- Node.js 18+
- Maven (or use included `mvnw` / `mvnw.cmd`)

## Run Locally

### Backend

```bash
cd backend
./mvnw spring-boot:run    # Windows: mvnw.cmd spring-boot:run
```

Server starts at **http://localhost:8080**

### Frontend

```bash
cd frontend
npm install
npm run dev
```

App runs at **http://localhost:5173**

### Both together (from repo root)

```bash
npm install
npm run dev
```

## API Documentation

Base URL: `http://localhost:8080`

### GET `/api/pokemon/{nameOrId}`

Fetch full Pokémon details.

```bash
curl -i http://localhost:8080/api/pokemon/pikachu
```

**Response headers:** `X-Cache: HIT` or `MISS`

**Sample response (abbreviated):**

```json
{
  "id": 25,
  "name": "Pikachu",
  "height": 4,
  "weight": 60,
  "baseExperience": 112,
  "types": ["electric"],
  "abilities": [
    { "name": "Static", "isHidden": false },
    { "name": "Lightning Rod", "isHidden": true }
  ],
  "stats": [{ "name": "Speed", "baseStat": 90 }],
  "spriteOfficial": "https://raw.githubusercontent.com/.../25.png",
  "description": "When several of these POKéMON gather...",
  "moves": ["Mega Punch", "Pay Day"],
  "weaknesses": ["Ground"],
  "genus": "Mouse Pokémon"
}
```

### GET `/api/pokemon?search={query}`

Search names (case-insensitive contains). Omit `search` for all names.

```bash
curl "http://localhost:8080/api/pokemon?search=char"
```

### GET `/api/pokemon/{name}/evolution`

```bash
curl http://localhost:8080/api/pokemon/bulbasaur/evolution
```

### GET `/api/pokemon/random`

Returns a random Pokémon (ID 1–1010).

```bash
curl http://localhost:8080/api/pokemon/random
```

### GET `/health`

```bash
curl http://localhost:8080/health
```

```json
{
  "status": "ok",
  "cacheStats": {
    "pokemonCacheSize": 3,
    "pokemonListCacheSize": 1,
    "evolutionCacheSize": 1
  }
}
```

### Error format

```json
{
  "error": true,
  "message": "Pokemon 'xyz' not found",
  "statusCode": 404
}
```

## Caching Strategy

| Cache | TTL | Max entries | Purpose |
|-------|-----|-------------|---------|
| `pokemon` | 10 min | 100 | Full Pokémon DTOs |
| `pokemonList` | 60 min | 5 | Sorted name list (~1300) |
| `evolution` | 30 min | 100 | Parsed evolution chains |

- **Caffeine** provides high-performance in-memory caching with LRU eviction and statistics.
- **Cache-aside:** `@Cacheable` on service methods; controller checks cache before call for `X-Cache` header.
- **Eviction logging:** Removal listener logs evictions; scheduled task logs hit rates every 5 minutes.

## Performance Decisions

1. **CompletableFuture** — `fetchPokemon` and `fetchSpecies` run in parallel to halve latency on cache miss.
2. **RestTemplate timeouts** — 5s connect, 8s read to avoid hanging threads.
3. **DTO projection** — Only required fields sent to the frontend; smaller payloads.
4. **Name list caching** — Autocomplete searches filter in-memory after one PokeAPI list fetch per hour.

## Project Structure

```text
backend/src/main/java/com/pokedex/
  ├── controller/     PokemonController, HealthController
  ├── service/        PokemonService
  ├── client/         PokeApiClient
  ├── cache/          CacheConfig, CacheStatsService
  ├── model/          DTOs
  ├── util/           PokemonMapper
  └── exception/      GlobalExceptionHandler

frontend/src/
  ├── api/            pokemonApi.js
  ├── hooks/          usePokemon.js
  ├── components/     UI components
  └── utils/          typeColors.js
```

## Screenshots

_Add screenshots of the search UI, Pokémon detail card, and evolution chain after running locally._

## Build for Production

```bash
# Backend JAR
cd backend && mvnw clean package -DskipTests
java -jar target/pokedex-0.0.1-SNAPSHOT.jar

# Frontend
cd frontend && npm run build
npm run preview
```

## License

MIT — for interview / educational use.
