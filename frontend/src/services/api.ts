import { useKeycloak } from '../auth/keycloak'

export function useApiFetch() {
  const { token } = useKeycloak()
  return async function apiFetch(input: string, init?: RequestInit) {
    const headers = new Headers(init?.headers)
    if (token) {
      headers.set('Authorization', `Bearer ${token}`)
    }
    return fetch(input, { ...init, headers })
  }
}
