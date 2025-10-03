import React from 'react'
import { createRoot } from 'react-dom/client'
import Routes from './Routes'
import { KeycloakProvider } from './auth/keycloak'
import { ErrorBoundary } from './components/ErrorBoundary'

createRoot(document.getElementById('root')!).render(
  <React.StrictMode>
    <ErrorBoundary>
      <KeycloakProvider>
        <Routes />
      </KeycloakProvider>
    </ErrorBoundary>
  </React.StrictMode>
)
