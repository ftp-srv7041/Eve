import React, { useEffect, useState } from 'react'
import { Link, useNavigate, useParams } from 'react-router-dom'
import { useApiFetch } from '../../services/api'
import { Header } from '../../ui/Header'
import type { GetEventDetails, UpdateEventRequest, UpdateTicketTypeRequest } from '../../types'

export default function EditEventPage() {
  const apiFetch = useApiFetch()
  const { eventId } = useParams()
  const navigate = useNavigate()

  const [event, setEvent] = useState<GetEventDetails | null>(null)
  const [form, setForm] = useState<UpdateEventRequest | null>(null)
  const [loading, setLoading] = useState(true)
  const [saving, setSaving] = useState(false)
  const [error, setError] = useState<string | null>(null)

  useEffect(() => {
    const load = async () => {
      setError(null)
      try {
        const res = await apiFetch(`/api/v1/events/${eventId}`)
        if (!res.ok) throw new Error(`HTTP ${res.status}`)
        const data = (await res.json()) as GetEventDetails
        setEvent(data)
        setForm({
          id: data.id,
          name: data.name,
          start: data.start,
          end: data.end,
          venue: data.venue,
          salesStart: data.salesStart,
          salesEnd: data.salesEnd,
          status: data.status,
          ticketTypes: data.ticketTypes.map((t) => ({ id: t.id, name: t.name, price: t.price, description: t.description, totalAvailable: t.totalAvailable })),
        })
      } catch (e: any) {
        setError(e.message || 'Failed to load event')
      } finally {
        setLoading(false)
      }
    }
    load()
  }, [eventId])

  const onChange = (e: React.ChangeEvent<HTMLInputElement | HTMLSelectElement>) => {
    if (!form) return
    const { name, value } = e.target
    setForm((prev) => prev ? { ...prev, [name]: value } : prev)
  }

  const onTicketChange = (idx: number, patch: Partial<UpdateTicketTypeRequest>) => {
    if (!form) return
    setForm((prev) => prev ? {
      ...prev,
      ticketTypes: prev.ticketTypes.map((t, i) => (i === idx ? { ...t, ...patch } : t)),
    } : prev)
  }

  const addTicketType = () => setForm((prev) => prev ? ({ ...prev, ticketTypes: [...prev.ticketTypes, { name: '', price: 0 }] }) : prev)
  const removeTicketType = (idx: number) => setForm((prev) => prev ? ({ ...prev, ticketTypes: prev.ticketTypes.filter((_, i) => i !== idx) }) : prev)

  const submit = async (e: React.FormEvent) => {
    e.preventDefault()
    if (!form) return
    setSaving(true)
    setError(null)
    try {
      const payload = {
        ...form,
        start: form.start || undefined,
        end: form.end || undefined,
        salesStart: form.salesStart || undefined,
        salesEnd: form.salesEnd || undefined,
      }
      const res = await apiFetch(`/api/v1/events/${form.id}`, {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload),
      })
      if (!res.ok) throw new Error(`HTTP ${res.status}`)
      navigate('/organizer')
    } catch (e: any) {
      setError(e.message || 'Failed to update event')
    } finally {
      setSaving(false)
    }
  }

  const onDelete = async () => {
    if (!form) return
    if (!confirm('Delete this event?')) return
    setSaving(true)
    setError(null)
    try {
      const res = await apiFetch(`/api/v1/events/${form.id}`, { method: 'DELETE' })
      if (!res.ok) throw new Error(`HTTP ${res.status}`)
      navigate('/organizer')
    } catch (e: any) {
      setError(e.message || 'Failed to delete event')
    } finally {
      setSaving(false)
    }
  }

  return (
    <div>
      <Header />
      <main style={{ padding: 24, maxWidth: 960, margin: '0 auto' }}>
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
          <h2>Edit Event</h2>
          <Link to="/organizer">Back</Link>
        </div>
        {loading && <p>Loading...</p>}
        {error && <p style={{ color: 'crimson' }}>{error}</p>}
        {form && (
          <form onSubmit={submit} style={{ display: 'grid', gap: 12 }}>
            <label>
              Name
              <input name="name" value={form.name} onChange={onChange} required />
            </label>
            <label>
              Venue
              <input name="venue" value={form.venue} onChange={onChange} required />
            </label>
            <label>
              Start (ISO)
              <input name="start" value={form.start ?? ''} onChange={onChange} />
            </label>
            <label>
              End (ISO)
              <input name="end" value={form.end ?? ''} onChange={onChange} />
            </label>
            <label>
              Sales Start (ISO)
              <input name="salesStart" value={form.salesStart ?? ''} onChange={onChange} />
            </label>
            <label>
              Sales End (ISO)
              <input name="salesEnd" value={form.salesEnd ?? ''} onChange={onChange} />
            </label>
            <label>
              Status
              <select name="status" value={form.status} onChange={onChange}>
                <option value="DRAFT">DRAFT</option>
                <option value="PUBLISHED">PUBLISHED</option>
                <option value="CANCELLED">CANCELLED</option>
              </select>
            </label>

            <fieldset style={{ border: '1px solid #ddd', padding: 12 }}>
              <legend>Ticket Types</legend>
              {form.ticketTypes.map((t, idx) => (
                <div key={idx} style={{ display: 'grid', gap: 8, gridTemplateColumns: '1fr 1fr 1fr auto', alignItems: 'end', marginBottom: 8 }}>
                  <label>
                    Name
                    <input value={t.name} onChange={(e) => onTicketChange(idx, { name: e.target.value })} required />
                  </label>
                  <label>
                    Price
                    <input type="number" step="0.01" value={t.price} onChange={(e) => onTicketChange(idx, { price: Number(e.target.value) })} required />
                  </label>
                  <label>
                    Total Available
                    <input type="number" value={t.totalAvailable ?? ''} onChange={(e) => onTicketChange(idx, { totalAvailable: e.target.value ? Number(e.target.value) : undefined })} />
                  </label>
                  <button type="button" onClick={() => removeTicketType(idx)}>Remove</button>
                  <label style={{ gridColumn: '1 / -1' }}>
                    Description
                    <input value={t.description ?? ''} onChange={(e) => onTicketChange(idx, { description: e.target.value || undefined })} />
                  </label>
                </div>
              ))}
              <button type="button" onClick={addTicketType}>Add Ticket Type</button>
            </fieldset>

            <div style={{ display: 'flex', gap: 8 }}>
              <button type="submit" disabled={saving}>{saving ? 'Saving...' : 'Save Changes'}</button>
              <button type="button" onClick={onDelete} disabled={saving} style={{ color: 'crimson' }}>Delete</button>
            </div>
          </form>
        )}
      </main>
    </div>
  )
}
