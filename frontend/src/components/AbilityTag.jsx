export default function AbilityTag({ ability }) {
  const hidden = ability.isHidden
  return (
    <span
      className={`px-3 py-1.5 rounded-lg text-sm font-medium border ${
        hidden
          ? 'bg-purple-500/20 border-purple-400/50 text-purple-200'
          : 'bg-slate-700/60 border-slate-500/40 text-slate-100'
      }`}
    >
      {ability.name}
      {hidden && <span className="ml-1.5 text-xs opacity-75">(Hidden)</span>}
    </span>
  )
}
