import React, { useEffect, useMemo, useState } from 'react'
import { useKeycloak } from './auth/keycloak'
import { useApiFetch } from './services/api'
import type { PublishedEvent } from './types'
import { Header } from './ui/Header'

export default function App() {
  const { initialized, authenticated, tokenParsed } = useKeycloak()
  const [events, setEvents] = useState<PublishedEvent[]>([])
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState<string | null>(null)

  const username = useMemo(() => (tokenParsed as any)?.preferred_username ?? null, [tokenParsed])

  const apiFetch = useApiFetch()

  useEffect(() => {
    // Fetch public published events (no token required)
    const load = async () => {
      setLoading(true)
      setError(null)
      try {
        const res = await apiFetch('/api/v1/published-events')
        if (!res.ok) throw new Error(`HTTP ${res.status}`)
        const page = await res.json()
        // Assuming Spring Data page with content
        setEvents(page.content ?? [])
      } catch (e: any) {
        setError(e.message ?? 'Failed to load events')
      } finally {
        setLoading(false)
      }
    }
    load()
  }, [])

  if (!initialized) {
    return <div style={{ padding: 24 }}>Loading authentication...</div>
  }

  return (
    <div style={{ fontFamily: 'system-ui, Arial, sans-serif' }}>
      <Header authenticated={authenticated} username={username ?? undefined} />
      <main style={{ padding: 24, maxWidth: 960, margin: '0 auto' }}>
        <h2>Published Events</h2>
        {loading && <p>Loading...</p>}
        {error && <p style={{ color: 'crimson' }}>{error}</p>}
        {!loading && !error && (
          <ul style={{ listStyle: 'none', padding: 0 }}>
            {events.map((ev) => (
              <li key={ev.id} style={{ border: '1px solid #ddd', padding: 16, borderRadius: 8, marginBottom: 12 }}>
                <h3 style={{ margin: '0 0 4px' }}>{ev.name}</h3>
                <div style={{ color: '#555' }}>{ev.venue}</div>
                <div style={{ color: '#555' }}>{new Date(ev.start).toLocaleString()} - {new Date(ev.end).toLocaleString()}</div>
              </li>
            ))}
            {events.length === 0 && (
              <li style={{ color: '#666' }}>No events found.</li>
            )}
          </ul>
        )}
      </main>
    </div>
  )
}
