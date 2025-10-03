# Frontend for Event Ticket Platform

This is a minimal React + Vite frontend configured with Keycloak for authentication.

- Login/Logout with Keycloak (Authorization Code + PKCE)
- Fetches published events from the backend

## Prerequisites
- Node.js 18+ (recommended)
- Keycloak running from docker-compose (at http://localhost:9090)
- Backend running on http://localhost:8080

## Configure Keycloak
Ensure you have a client configured as described in the backend README:
- Realm: event-ticket-platform
- Client ID: event-ticket-platform-app
- Valid redirect URIs: http://localhost:5173
- Web origins: http://localhost:5173

## Install and Run

```bash
# from repository root
cd frontend
npm install

# start dev server
npm run dev
```

The dev server runs at http://localhost:5173.

## Build
```bash
npm run build
npm run preview
```
