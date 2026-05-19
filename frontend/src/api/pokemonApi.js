import axios from 'axios'

const API_BASE = 'http://localhost:8080/api/pokemon'

const client = axios.create({
  baseURL: API_BASE,
  timeout: 15000,
})

function parseCacheHeader(response) {
  const cache = response.headers['x-cache']
  return cache === 'HIT' ? 'HIT' : 'MISS'
}

export async function getPokemon(nameOrId) {
  const response = await client.get(`/${encodeURIComponent(nameOrId)}`)
  return { data: response.data, cacheStatus: parseCacheHeader(response) }
}

export async function searchPokemon(query) {
  const params = query ? { search: query } : {}
  const response = await client.get('', { params })
  return response.data
}

export async function getEvolution(name) {
  const response = await client.get(`/${encodeURIComponent(name)}/evolution`)
  return { data: response.data, cacheStatus: parseCacheHeader(response) }
}

export async function getRandomPokemon() {
  const response = await client.get('/random')
  return { data: response.data, cacheStatus: parseCacheHeader(response) }
}
