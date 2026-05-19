export const typeColors = {
  normal: { bg: '#A8A77A', text: '#1a1a1a', light: '#C6C5A8' },
  fire: { bg: '#EE8130', text: '#fff', light: '#F5A66B' },
  water: { bg: '#6390F0', text: '#fff', light: '#8BABF5' },
  electric: { bg: '#F7D02C', text: '#1a1a1a', light: '#F9DE6B' },
  grass: { bg: '#7AC74C', text: '#1a1a1a', light: '#9DD67A' },
  ice: { bg: '#96D9D6', text: '#1a1a1a', light: '#B8E8E6' },
  fighting: { bg: '#C22E28', text: '#fff', light: '#D65C57' },
  poison: { bg: '#A33EA1', text: '#fff', light: '#C06BBE' },
  ground: { bg: '#E2BF65', text: '#1a1a1a', light: '#EBD294' },
  flying: { bg: '#A98FF3', text: '#fff', light: '#C4B3F7' },
  psychic: { bg: '#F95587', text: '#fff', light: '#FB86AB' },
  bug: { bg: '#A6B91A', text: '#1a1a1a', light: '#BDD048' },
  rock: { bg: '#B6A136', text: '#fff', light: '#CBB965' },
  ghost: { bg: '#735797', text: '#fff', light: '#967FB5' },
  dragon: { bg: '#6F35FC', text: '#fff', light: '#9667FD' },
  dark: { bg: '#705746', text: '#fff', light: '#947A6B' },
  steel: { bg: '#B7B7CE', text: '#1a1a1a', light: '#D0D0E0' },
  fairy: { bg: '#D685AD', text: '#1a1a1a', light: '#E4A8C4' },
}

export function getTypeColor(type) {
  const key = type?.toLowerCase()
  return typeColors[key] || { bg: '#6b7280', text: '#fff', light: '#9ca3af' }
}

export function getCardTheme(primaryType) {
  const colors = getTypeColor(primaryType)
  return {
    background: `linear-gradient(145deg, ${colors.light}22 0%, #0f172a 55%, #020617 100%)`,
    accent: colors.bg,
    border: `${colors.bg}55`,
  }
}
