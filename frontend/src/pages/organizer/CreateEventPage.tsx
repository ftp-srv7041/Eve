import React, { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { useApiFetch } from '../../services/api'
import { Header } from '../../ui/Header'
import type { CreateEventRequest, CreateTicketTypeRequest } from '../../types'

export default function CreateEventPage() {
  const apiFetch = useApiFetch()
  const navigate = useNavigate()
  const [form, setForm] = useState<CreateEventRequest>({
    name: '',
    start: '',
    end: '',
    venue: '',
    salesStart: '',
    salesEnd: '',
    status: 'DRAFT',
    ticketTypes: [{ name: '', price: 0 }],
  })
  const [saving, setSaving] = useState(false)
  const [error, setError] = useState<string | null>(null)

  const onChange = (e: React.ChangeEvent<HTMLInputElement | HTMLSelectElement>) => {
    const { name, value } = e.target
    setForm((prev) => ({ ...prev, [name]: value }))
  }

  const onTicketChange = (idx: number, patch: Partial<CreateTicketTypeRequest>) => {
    setForm((prev) => ({
      ...prev,
      ticketTypes: prev.ticketTypes.map((t, i) => (i === idx ? { ...t, ...patch } : t)),
    }))
  }

  const addTicketType = () => setForm((p) => ({ ...p, ticketTypes: [...p.ticketTypes, { name: '', price: 0 }] }))
  const removeTicketType = (idx: number) => setForm((p) => ({ ...p, ticketTypes: p.ticketTypes.filter((_, i) => i !== idx) }))

  const submit = async (e: React.FormEvent) => {
    e.preventDefault()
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
      const res = await apiFetch('/api/v1/events', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload),
      })
      if (!res.ok) throw new Error(`HTTP ${res.status}`)
      navigate('/organizer')
    } catch (e: any) {
      setError(e.message || 'Failed to create event')
    } finally {
      setSaving(false)
    }
  }

  return (
    <div>
      <Header />
      <main style={{ padding: 24, maxWidth: 960, margin: '0 auto' }}>
        <h2>Create Event</h2>
        {error && <p style={{ color: 'crimson' }}>{error}</p>}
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
            Start (ISO date-time)
            <input name="start" value={form.start} onChange={onChange} placeholder="2025-12-31T18:00:00" />
          </label>
          <label>
            End (ISO date-time)
            <input name="end" value={form.end} onChange={onChange} placeholder="2025-12-31T21:00:00" />
          </label>
          <label>
            Sales Start (ISO)
            <input name="salesStart" value={form.salesStart} onChange={onChange} />
          </label>
          <label>
            Sales End (ISO)
            <input name="salesEnd" value={form.salesEnd} onChange={onChange} />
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

          <div>
            <button type="submit" disabled={saving}>{saving ? 'Saving...' : 'Create Event'}</button>
          </div>
        </form>
      </main>
    </div>
  )
}
