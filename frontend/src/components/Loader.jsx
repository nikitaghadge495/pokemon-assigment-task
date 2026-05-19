import { motion } from 'framer-motion'

export default function Loader() {
  return (
    <motion.div
      className="flex flex-col items-center justify-center py-20 gap-4"
      initial={{ opacity: 0 }}
      animate={{ opacity: 1 }}
    >
      <motion.div
        className="w-16 h-16 rounded-full border-4 border-red-500 border-t-white"
        animate={{ rotate: 360 }}
        transition={{ duration: 0.8, repeat: Infinity, ease: 'linear' }}
      />
      <p className="text-slate-300 text-lg font-medium">Searching the Pokédex...</p>
    </motion.div>
  )
}
