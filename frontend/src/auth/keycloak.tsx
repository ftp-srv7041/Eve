import React, { createContext, useContext, useEffect, useMemo, useState } from 'react'
import Keycloak, { KeycloakConfig, KeycloakTokenParsed } from 'keycloak-js'

const keycloakConfig: KeycloakConfig = {
  url: import.meta.env.VITE_KEYCLOAK_URL || 'http://localhost:9090',
  realm: import.meta.env.VITE_KEYCLOAK_REALM || 'event-ticket-platform',
  clientId: import.meta.env.VITE_KEYCLOAK_CLIENT_ID || 'event-ticket-platform-app',
}

let keycloak: Keycloak | null = null

const getKeycloakInstance = () => {
  if (!keycloak) {
    keycloak = new Keycloak(keycloakConfig)
  }
  return keycloak
}

const isKeycloakInitialized = () => {
  const instance = getKeycloakInstance()
  return instance.authenticated !== undefined
}

interface KeycloakCtx {
  initialized: boolean
  authenticated: boolean
  token?: string
  tokenParsed?: KeycloakTokenParsed
  login: () => void
  logout: () => void
}

const Ctx = createContext<KeycloakCtx | undefined>(undefined)

export function KeycloakProvider({ children }: { children: React.ReactNode }) {
  const [initialized, setInitialized] = useState(false)
  const [authenticated, setAuthenticated] = useState(false)
  const [token, setToken] = useState<string | undefined>(undefined)
  const [tokenParsed, setTokenParsed] = useState<KeycloakTokenParsed | undefined>(undefined)

  useEffect(() => {
    // Skip Keycloak initialization for now - set as initialized and authenticated
    setAuthenticated(true)
    setToken('dummy-token')
    setTokenParsed({} as KeycloakTokenParsed)
    setInitialized(true)
  }, [])

  const ctxValue = useMemo<KeycloakCtx>(() => ({
    initialized,
    authenticated,
    token,
    tokenParsed,
    login: () => {
      const instance = getKeycloakInstance()
      if (isKeycloakInitialized()) {
        instance.login({
          redirectUri: `${window.location.origin}/organizer`
        })
      } else {
        console.warn('Keycloak not initialized yet, retrying...')
        setTimeout(() => {
          if (isKeycloakInitialized()) {
            instance.login({
              redirectUri: `${window.location.origin}/organizer`
            })
          } else {
            console.error('Keycloak initialization failed')
          }
        }, 1000)
      }
    },
    logout: () => getKeycloakInstance().logout({ redirectUri: window.location.origin }),
  }), [initialized, authenticated, token, tokenParsed])

  return <Ctx.Provider value={ctxValue}>{children}</Ctx.Provider>
}

export function useKeycloak() {
  const ctx = useContext(Ctx)
  if (!ctx) throw new Error('useKeycloak must be used within KeycloakProvider')
  return ctx
}
