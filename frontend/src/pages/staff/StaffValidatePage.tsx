import React, { useState } from 'react'
import { Header } from '../../ui/Header'
import { useApiFetch } from '../../services/api'
import type { TicketValidationMethod, TicketValidationRequest, TicketValidationResponse } from '../../types'

export default function StaffValidatePage() {
  const apiFetch = useApiFetch()
  const [method, setMethod] = useState<TicketValidationMethod>('QR_SCAN')
  const [id, setId] = useState('')
  const [result, setResult] = useState<TicketValidationResponse | null>(null)
  const [error, setError] = useState<string | null>(null)
  const [loading, setLoading] = useState(false)

  const submit = async (e: React.FormEvent) => {
    e.preventDefault()
    setError(null)
    setResult(null)
    setLoading(true)
    try {
      const payload: TicketValidationRequest = { id, method }
      const res = await apiFetch('/api/v1/ticket-validations', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload),
      })
      if (!res.ok) throw new Error(`HTTP ${res.status}`)
      const data = (await res.json()) as TicketValidationResponse
      setResult(data)
    } catch (e: any) {
      setError(e.message || 'Validation failed')
    } finally {
      setLoading(false)
    }
  }

  return (
    <div>
      <Header />
      <main style={{ padding: 24, maxWidth: 720, margin: '0 auto' }}>
        <h2>Validate Ticket</h2>
        <form onSubmit={submit} style={{ display: 'grid', gap: 12 }}>
          <label>
            Method
            <select value={method} onChange={(e) => setMethod(e.target.value as TicketValidationMethod)}>
              <option value="QR_SCAN">QR Scan</option>
              <option value="MANUAL">Manual</option>
            </select>
          </label>
          <label>
            {method === 'QR_SCAN' ? 'QR Code ID (UUID)' : 'Ticket ID (UUID)'}
            <input value={id} onChange={(e) => setId(e.target.value)} placeholder="e.g., 3fa85f64-5717-4562-b3fc-2c963f66afa6" required />
          </label>
          <div>
            <button type="submit" disabled={loading}>{loading ? 'Validating...' : 'Validate'}</button>
          </div>
        </form>
        {error && <p style={{ color: 'crimson' }}>{error}</p>}
        {result && (
          <div style={{ marginTop: 16, padding: 12, border: '1px solid #ddd', borderRadius: 8 }}>
            <div><strong>Ticket ID:</strong> {result.ticketId}</div>
            <div><strong>Status:</strong> {result.status}</div>
          </div>
        )}
      </main>
    </div>
  )
}
