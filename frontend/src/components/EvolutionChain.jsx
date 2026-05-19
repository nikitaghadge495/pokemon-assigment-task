import { motion } from 'framer-motion'

export default function EvolutionChain({ stages, onSelect }) {
  if (!stages?.length) {
    return <p className="text-slate-400 text-sm">No evolution data available.</p>
  }

  return (
    <motion.div
      className="flex flex-wrap items-center justify-center gap-2 sm:gap-4"
      initial={{ opacity: 0 }}
      animate={{ opacity: 1 }}
    >
      {stages.map((stage, i) => (
        <motion.div key={`${stage.name}-${i}`} className="flex items-center gap-2 sm:gap-4">
          <button
            type="button"
            onClick={() => onSelect?.(stage.name)}
            className="flex flex-col items-center gap-1 p-2 rounded-xl hover:bg-white/10 transition-colors group"
          >
            <img
              src={stage.sprite}
              alt={stage.name}
              className="w-16 h-16 sm:w-20 sm:h-20 object-contain drop-shadow-lg group-hover:scale-110 transition-transform"
            />
            <span className="text-sm font-semibold text-white">{stage.name}</span>
            {stage.minLevel && (
              <span className="text-xs text-slate-400">Lv. {stage.minLevel}</span>
            )}
          </button>
          {i < stages.length - 1 && (
            <span className="text-2xl text-slate-500 select-none">→</span>
          )}
        </motion.div>
      ))}
    </motion.div>
  )
}
