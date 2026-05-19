import { motion } from 'framer-motion'
import { useState } from 'react'
import { getCardTheme } from '../utils/typeColors'
import AbilityTag from './AbilityTag'
import EvolutionChain from './EvolutionChain'
import StatBar from './StatBar'
import TypeBadge from './TypeBadge'

export default function PokemonCard({ pokemon, evolution, cacheStatus, onEvolutionSelect }) {
  const [shiny, setShiny] = useState(false)
  const primaryType = pokemon.types?.[0] || 'normal'
  const theme = getCardTheme(primaryType)

  const sprite = shiny
    ? pokemon.spriteShiny || pokemon.spriteDefault
    : pokemon.spriteOfficial || pokemon.spriteDefault

  const formatId = `#${String(pokemon.id).padStart(3, '0')}`
  const heightM = (pokemon.height / 10).toFixed(1)
  const weightKg = (pokemon.weight / 10).toFixed(1)

  return (
    <motion.article
      key={pokemon.id}
      className="rounded-3xl border shadow-2xl overflow-hidden backdrop-blur-md"
      style={{ background: theme.background, borderColor: theme.border }}
      initial={{ opacity: 0, y: 24, scale: 0.98 }}
      animate={{ opacity: 1, y: 0, scale: 1 }}
      transition={{ duration: 0.45, ease: 'easeOut' }}
    >
      <div className="flex flex-wrap items-center justify-between gap-2 px-4 sm:px-6 py-3 border-b border-white/10">
        <span
          className={`text-xs font-bold px-3 py-1 rounded-full ${
            cacheStatus === 'HIT'
              ? 'bg-emerald-500/20 text-emerald-300 border border-emerald-500/40'
              : 'bg-sky-500/20 text-sky-300 border border-sky-500/40'
          }`}
        >
          {cacheStatus === 'HIT' ? '⚡ Cached' : '🌐 Fresh'}
        </span>
        {pokemon.genus && <span className="text-sm text-slate-300 italic">{pokemon.genus}</span>}
      </div>

      <div className="grid lg:grid-cols-2 gap-6 p-4 sm:p-8">
        <div className="flex flex-col items-center">
          <motion.img
            src={sprite}
            alt={pokemon.name}
            className="w-48 h-48 sm:w-64 sm:h-64 object-contain drop-shadow-2xl"
            initial={{ scale: 0.8, opacity: 0 }}
            animate={{ scale: 1, opacity: 1 }}
            transition={{ type: 'spring', stiffness: 200 }}
          />
          <button
            type="button"
            onClick={() => setShiny((s) => !s)}
            className="mt-3 px-4 py-2 rounded-xl text-sm font-medium bg-white/10 hover:bg-white/20 border border-white/20 transition-colors"
          >
            {shiny ? '✨ Shiny' : 'Normal'} ↔ Toggle
          </button>
        </div>

        <div className="space-y-5">
          <div>
            <h2 className="text-3xl sm:text-4xl font-black text-white tracking-tight">{pokemon.name}</h2>
            <p className="text-slate-400 font-mono text-lg">{formatId}</p>
            <div className="flex flex-wrap gap-2 mt-3">
              {pokemon.types?.map((t) => (
                <TypeBadge key={t} type={t} />
              ))}
            </div>
          </div>

          <div className="grid grid-cols-3 gap-3 text-center">
            <div className="rounded-xl bg-black/25 p-3">
              <p className="text-xs text-slate-400 uppercase">Height</p>
              <p className="text-lg font-bold">{heightM} m</p>
            </div>
            <div className="rounded-xl bg-black/25 p-3">
              <p className="text-xs text-slate-400 uppercase">Weight</p>
              <p className="text-lg font-bold">{weightKg} kg</p>
            </div>
            <div className="rounded-xl bg-black/25 p-3">
              <p className="text-xs text-slate-400 uppercase">Base EXP</p>
              <p className="text-lg font-bold">{pokemon.baseExperience}</p>
            </div>
          </div>

          {pokemon.description && (
            <p
              className="text-slate-300 text-sm leading-relaxed italic border-l-4 pl-4"
              style={{ borderColor: theme.accent }}
            >
              {pokemon.description}
            </p>
          )}
        </div>
      </div>

      <div className="px-4 sm:px-8 pb-8 space-y-8">
        <section>
          <h3 className="text-lg font-bold mb-3 text-white">Abilities</h3>
          <div className="flex flex-wrap gap-2">
            {pokemon.abilities?.map((a) => (
              <AbilityTag key={a.name} ability={a} />
            ))}
          </div>
        </section>

        <section>
          <h3 className="text-lg font-bold mb-3 text-white">Base Stats</h3>
          <div className="space-y-3 max-w-md">
            {pokemon.stats?.map((stat, i) => (
              <StatBar key={stat.name} name={stat.name} value={stat.baseStat} index={i} />
            ))}
          </div>
        </section>

        {pokemon.weaknesses?.length > 0 && (
          <section>
            <h3 className="text-lg font-bold mb-3 text-white">Weaknesses</h3>
            <div className="flex flex-wrap gap-2">
              {pokemon.weaknesses.map((w) => (
                <TypeBadge key={w} type={w} />
              ))}
            </div>
          </section>
        )}

        <section>
          <h3 className="text-lg font-bold mb-3 text-white">Evolution Chain</h3>
          <EvolutionChain stages={evolution?.stages} onSelect={onEvolutionSelect} />
        </section>

        {pokemon.moves?.length > 0 && (
          <section>
            <h3 className="text-lg font-bold mb-3 text-white">Moves</h3>
            <div className="flex flex-wrap gap-2">
              {pokemon.moves.map((move) => (
                <span
                  key={move}
                  className="px-3 py-1 rounded-full text-xs font-medium bg-slate-700/70 text-slate-200 border border-slate-600/50"
                >
                  {move}
                </span>
              ))}
            </div>
          </section>
        )}
      </div>
    </motion.article>
  )
}
