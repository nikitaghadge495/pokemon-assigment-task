import { motion } from 'framer-motion'
import { useEffect, useRef, useState } from 'react'
import { searchPokemon } from '../api/pokemonApi'

export default function SearchBar({ onSearch, onRandom, loading }) {
  const [query, setQuery] = useState('')
  const [suggestions, setSuggestions] = useState([])
  const [showDropdown, setShowDropdown] = useState(false)
  const debounceRef = useRef(null)
  const wrapperRef = useRef(null)

  useEffect(() => {
    if (debounceRef.current) clearTimeout(debounceRef.current)

    if (!query.trim()) {
      setSuggestions([])
      return
    }

    debounceRef.current = setTimeout(async () => {
      try {
        const results = await searchPokemon(query.trim())
        setSuggestions(results.slice(0, 12))
        setShowDropdown(true)
      } catch {
        setSuggestions([])
      }
    }, 300)

    return () => clearTimeout(debounceRef.current)
  }, [query])

  useEffect(() => {
    function handleClickOutside(e) {
      if (wrapperRef.current && !wrapperRef.current.contains(e.target)) {
        setShowDropdown(false)
      }
    }
    document.addEventListener('mousedown', handleClickOutside)
    return () => document.removeEventListener('mousedown', handleClickOutside)
  }, [])

  const submit = (value) => {
    const term = (value ?? query).trim()
    if (!term) return
    setShowDropdown(false)
    onSearch(term)
  }

  return (
    <motion.div ref={wrapperRef} className="relative w-full max-w-xl mx-auto">
      <div className="flex gap-2">
        <motion.div
          className="relative flex-1"
          initial={{ opacity: 0, y: -8 }}
          animate={{ opacity: 1, y: 0 }}
        >
          <input
            type="text"
            value={query}
            onChange={(e) => setQuery(e.target.value)}
            onKeyDown={(e) => e.key === 'Enter' && submit()}
            onFocus={() => suggestions.length > 0 && setShowDropdown(true)}
            placeholder="Search Pokémon by name or ID..."
            className="w-full px-5 py-3.5 rounded-2xl bg-slate-800/80 border border-slate-600/50 text-white placeholder-slate-400 focus:outline-none focus:ring-2 focus:ring-red-500/60 focus:border-red-500/40 shadow-lg backdrop-blur-sm"
            disabled={loading}
          />
          {showDropdown && suggestions.length > 0 && (
            <ul className="absolute z-50 w-full mt-2 py-2 rounded-xl bg-slate-800 border border-slate-600/50 shadow-2xl max-h-60 overflow-y-auto">
              {suggestions.map((name) => (
                <li key={name}>
                  <button
                    type="button"
                    className="w-full px-4 py-2.5 text-left text-slate-200 hover:bg-red-500/20 capitalize transition-colors"
                    onClick={() => {
                      setQuery(name)
                      submit(name)
                    }}
                  >
                    {name.replace(/-/g, ' ')}
                  </button>
                </li>
              ))}
            </ul>
          )}
        </motion.div>
        <button
          type="button"
          onClick={() => submit()}
          disabled={loading}
          className="px-5 py-3.5 rounded-2xl bg-red-600 hover:bg-red-500 disabled:opacity-50 font-semibold shadow-lg transition-colors"
        >
          Search
        </button>
        <button
          type="button"
          onClick={onRandom}
          disabled={loading}
          className="px-4 py-3.5 rounded-2xl bg-amber-500 hover:bg-amber-400 disabled:opacity-50 font-semibold shadow-lg transition-colors whitespace-nowrap"
          title="Random Pokémon"
        >
          🎲 Random
        </button>
      </div>
    </motion.div>
  )
}
