import { motion } from 'framer-motion'

function barColor(value) {
  if (value < 50) return '#ef4444'
  if (value < 80) return '#eab308'
  return '#22c55e'
}

export default function StatBar({ name, value, index = 0 }) {
  const percent = Math.min(100, (value / 255) * 100)
  const color = barColor(value)

  return (
    <motion.div
      className="space-y-1"
      initial={{ opacity: 0, x: -12 }}
      animate={{ opacity: 1, x: 0 }}
      transition={{ delay: index * 0.05 }}
    >
      <motion.div
        className="flex justify-between text-sm"
        initial={{ opacity: 0, y: 4 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ delay: index * 0.05 }}
      >
        <span className="text-slate-300 capitalize">{name}</span>
        <span className="font-semibold text-white">{value}</span>
      </motion.div>
      <div className="h-2.5 rounded-full bg-slate-700/80 overflow-hidden">
        <motion.div
          className="h-full rounded-full"
          style={{ backgroundColor: color }}
          initial={{ width: 0 }}
          animate={{ width: `${percent}%` }}
          transition={{ duration: 0.6, delay: index * 0.05, ease: 'easeOut' }}
        />
      </div>
    </motion.div>
  )
}
