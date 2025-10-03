import React, { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { useApiFetch } from '../../services/api'
import { Header } from '../../ui/Header'
import type { ListEvent, Page } from '../../types'

export default function OrganizerEventsPage() {
  const apiFetch = useApiFetch()
  const [page, setPage] = useState<Page<ListEvent> | null>(null)
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState<string | null>(null)

  const load = async (pageNum = 0) => {
    setLoading(true)
    setError(null)
    try {
      const res = await apiFetch(`/api/v1/events?page=${pageNum}&size=10`)
      if (!res.ok) throw new Error(`HTTP ${res.status}`)
      const data = (await res.json()) as Page<ListEvent>
      setPage(data)
    } catch (e: any) {
      setError(e.message || 'Failed to load events')
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => {
    load(0)
  }, [])

  return (
    <div>
      <Header />
      <main style={{ padding: 24, maxWidth: 960, margin: '0 auto' }}>
        <h2>Your Events</h2>
        <div style={{ marginBottom: 12 }}>
          <Link to="/organizer/new"><button>Create New Event</button></Link>
        </div>
        {loading && <p>Loading...</p>}
        {error && <p style={{ color: 'crimson' }}>{error}</p>}
        {page && (
          <>
            <ul style={{ listStyle: 'none', padding: 0 }}>
              {page.content.map((ev) => (
                <li key={ev.id} style={{ border: '1px solid #ddd', padding: 16, borderRadius: 8, marginBottom: 12 }}>
                  <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
                    <div>
                      <h3 style={{ margin: '0 0 4px' }}>{ev.name}</h3>
                      <div style={{ color: '#555' }}>{ev.venue}</div>
                    </div>
                    <div style={{ display: 'flex', gap: 8 }}>
                      <Link to={`/organizer/events/${ev.id}`}><button>Edit</button></Link>
                    </div>
                  </div>
                </li>
              ))}
              {page.content.length === 0 && <li>No events found.</li>}
            </ul>
            <div style={{ display: 'flex', gap: 8 }}>
              <button disabled={page.number === 0} onClick={() => load(page.number - 1)}>Previous</button>
              <span>Page {page.number + 1} of {page.totalPages}</span>
              <button disabled={page.number + 1 >= page.totalPages} onClick={() => load(page.number + 1)}>Next</button>
            </div>
          </>
        )}
      </main>
    </div>
  )
}
