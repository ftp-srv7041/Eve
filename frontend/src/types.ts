export type PublishedEvent = {
  id: string
  name: string
  start: string
  end: string
  venue: string
}

export type ListEventTicketType = {
  id: string
  name: string
  price: number
  description?: string
  totalAvailable?: number
}

export type ListEvent = {
  id: string
  name: string
  start: string
  end: string
  venue: string
  salesStart?: string
  salesEnd?: string
  status: 'DRAFT' | 'PUBLISHED' | 'CANCELLED' | string
  ticketTypes: ListEventTicketType[]
}

export type Page<T> = {
  content: T[]
  totalElements: number
  totalPages: number
  number: number
  size: number
}

export type CreateTicketTypeRequest = {
  name: string
  price: number
  description?: string
  totalAvailable?: number
}

export type CreateEventRequest = {
  name: string
  start?: string
  end?: string
  venue: string
  salesStart?: string
  salesEnd?: string
  status: 'DRAFT' | 'PUBLISHED' | 'CANCELLED' | string
  ticketTypes: CreateTicketTypeRequest[]
}

export type UpdateTicketTypeRequest = CreateTicketTypeRequest & { id?: string }

export type GetEventDetails = ListEvent & {
  createdAt?: string
  updatedAt?: string
}

export type UpdateEventRequest = {
  id: string
  name: string
  start?: string
  end?: string
  venue: string
  salesStart?: string
  salesEnd?: string
  status: 'DRAFT' | 'PUBLISHED' | 'CANCELLED' | string
  ticketTypes: UpdateTicketTypeRequest[]
}

export type TicketValidationMethod = 'QR_SCAN' | 'MANUAL'

export type TicketValidationRequest = {
  id: string
  method: TicketValidationMethod
}

export type TicketValidationResponse = {
  ticketId: string
  status: 'VALID' | 'INVALID' | string
}
