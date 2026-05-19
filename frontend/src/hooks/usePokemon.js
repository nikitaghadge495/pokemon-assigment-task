import { useCallback, useRef, useState } from 'react'
import { getEvolution, getPokemon, getRandomPokemon } from '../api/pokemonApi'

const RECENT_KEY = 'pokedex-recent'
const MAX_RECENT = 5

function loadRecent() {
  try {
    const raw = localStorage.getItem(RECENT_KEY)
    return raw ? JSON.parse(raw) : []
  } catch {
    return []
  }
}

function saveRecent(entry) {
  const recent = loadRecent().filter((r) => r.name !== entry.name)
  recent.unshift(entry)
  localStorage.setItem(RECENT_KEY, JSON.stringify(recent.slice(0, MAX_RECENT)))
}

export function usePokemon() {
  const [pokemon, setPokemon] = useState(null)
  const [evolution, setEvolution] = useState(null)
  const [cacheStatus, setCacheStatus] = useState(null)
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState(null)
  const [recent, setRecent] = useState(loadRecent)
  const lastQueryRef = useRef(null)

  const fetchPokemon = useCallback(async (nameOrId) => {
    if (!nameOrId?.toString().trim()) return
    lastQueryRef.current = nameOrId
    setLoading(true)
    setError(null)
    setPokemon(null)
    setEvolution(null)

    try {
      const { data, cacheStatus: cache } = await getPokemon(nameOrId)
      setPokemon(data)
      setCacheStatus(cache)

      const entry = { name: data.name, id: data.id, sprite: data.spriteOfficial || data.spriteDefault }
      saveRecent(entry)
      setRecent(loadRecent())

      try {
        const { data: evoData } = await getEvolution(data.name)
        setEvolution(evoData)
      } catch {
        setEvolution({ stages: [] })
      }
    } catch (err) {
      const message = err.response?.data?.message || err.message || 'Failed to fetch Pokémon'
      setError(message)
    } finally {
      setLoading(false)
    }
  }, [])

  const fetchRandom = useCallback(async () => {
    setLoading(true)
    setError(null)
    setPokemon(null)
    setEvolution(null)

    try {
      const { data, cacheStatus: cache } = await getRandomPokemon()
      setPokemon(data)
      setCacheStatus(cache)

      const entry = { name: data.name, id: data.id, sprite: data.spriteOfficial || data.spriteDefault }
      saveRecent(entry)
      setRecent(loadRecent())

      try {
        const { data: evoData } = await getEvolution(data.name)
        setEvolution(evoData)
      } catch {
        setEvolution({ stages: [] })
      }
    } catch (err) {
      const message = err.response?.data?.message || err.message || 'Failed to fetch random Pokémon'
      setError(message)
    } finally {
      setLoading(false)
    }
  }, [])

  const retry = useCallback(() => {
    setError(null)
    if (lastQueryRef.current) {
      fetchPokemon(lastQueryRef.current)
    }
  }, [fetchPokemon])

  return {
    pokemon,
    evolution,
    cacheStatus,
    loading,
    error,
    recent,
    fetchPokemon,
    fetchRandom,
    retry,
  }
}
