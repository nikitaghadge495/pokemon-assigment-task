import { getTypeColor } from '../utils/typeColors'

export default function TypeBadge({ type }) {
  const colors = getTypeColor(type)
  return (
    <span
      className="px-3 py-1 rounded-full text-xs font-bold uppercase tracking-wide shadow-sm"
      style={{ backgroundColor: colors.bg, color: colors.text }}
    >
      {type}
    </span>
  )
}
