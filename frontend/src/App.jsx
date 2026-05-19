import { motion } from 'framer-motion'
import Loader from './components/Loader'
import PokemonCard from './components/PokemonCard'
import SearchBar from './components/SearchBar'
import { usePokemon } from './hooks/usePokemon'

function ErrorState({ message, onRetry }) {
  const isNotFound = message?.toLowerCase().includes('not found')

  return (
    <motion.div
      className="text-center py-16 px-6 rounded-2xl bg-slate-800/50 border border-slate-600/40"
      initial={{ opacity: 0, scale: 0.95 }}
      animate={{ opacity: 1, scale: 1 }}
    >
      <div className="text-6xl mb-4">{isNotFound ? '🔴' : '⚠️'}</div>
      <h3 className="text-xl font-bold text-white mb-2">
        {isNotFound ? 'Pokémon not found!' : 'Something went wrong'}
      </h3>
      <p className="text-slate-400 mb-6">{message}</p>
      {!isNotFound && (
        <button
          type="button"
          onClick={onRetry}
          className="px-6 py-2.5 rounded-xl bg-red-600 hover:bg-red-500 font-semibold transition-colors"
        >
          Retry
        </button>
      )}
    </motion.div>
  )
}

export default function App() {
  const {
    pokemon,
    evolution,
    cacheStatus,
    loading,
    error,
    recent,
    fetchPokemon,
    fetchRandom,
    retry,
  } = usePokemon()

  const handleSearch = (term) => fetchPokemon(term)
  const handleEvolutionSelect = (name) => fetchPokemon(name)

  return (
    <div className="min-h-screen pb-16">
      <header className="pt-10 pb-8 px-4 text-center">
        <motion.h1
          className="text-4xl sm:text-5xl font-black tracking-tight"
          initial={{ opacity: 0, y: -20 }}
          animate={{ opacity: 1, y: 0 }}
        >
          <span className="text-red-500">Poké</span>
          <span className="text-white">dex</span>
          <span className="text-slate-400 font-normal text-lg ml-2">Search Engine</span>
        </motion.h1>
        <motion.p
          className="text-slate-400 mt-2 max-w-lg mx-auto"
          initial={{ opacity: 0 }}
          animate={{ opacity: 1 }}
          transition={{ delay: 0.15 }}
        >
          Search any Pokémon by name or ID. Powered by Spring Boot + PokeAPI.
        </motion.p>
      </header>

      <main className="max-w-4xl mx-auto px-4 space-y-6">
        <SearchBar onSearch={handleSearch} onRandom={fetchRandom} loading={loading} />

        {recent.length > 0 && (
          <motion.div
            initial={{ opacity: 0 }}
            animate={{ opacity: 1 }}
            className="flex flex-wrap gap-2 justify-center"
          >
            <span className="text-slate-500 text-sm w-full text-center mb-1">Recent searches</span>
            {recent.map((item) => (
              <button
                key={item.id}
                type="button"
                onClick={() => fetchPokemon(item.name)}
                className="flex items-center gap-2 px-3 py-1.5 rounded-full bg-slate-800/80 border border-slate-600/50 hover:border-red-500/50 transition-colors text-sm"
              >
                <img src={item.sprite} alt="" className="w-6 h-6 object-contain" />
                <span className="capitalize">{item.name}</span>
              </button>
            ))}
          </motion.div>
        )}

        {loading && <Loader />}

        {error && !loading && <ErrorState message={error} onRetry={retry} />}

        {pokemon && !loading && !error && (
          <PokemonCard
            pokemon={pokemon}
            evolution={evolution}
            cacheStatus={cacheStatus}
            onEvolutionSelect={handleEvolutionSelect}
          />
        )}

        {!pokemon && !loading && !error && (
          <motion.p
            className="text-center text-slate-500 py-12"
            initial={{ opacity: 0 }}
            animate={{ opacity: 1 }}
          >
            Try searching for <strong className="text-slate-300">pikachu</strong>,{' '}
            <strong className="text-slate-300">charizard</strong>, or hit Random!
          </motion.p>
        )}
      </main>
    </div>
  )
}
