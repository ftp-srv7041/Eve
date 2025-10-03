import React from 'react'
import { Link } from 'react-router-dom'
import { useKeycloak } from '../auth/keycloak'

export function Header() {
  const { authenticated, tokenParsed, login, logout } = useKeycloak()
  const roles: string[] = (tokenParsed as any)?.realm_access?.roles ?? []
  const isOrganizer = roles.includes('ROLE_ORGANIZER')
  const isStaff = roles.includes('ROLE_STAFF')
  const username = (tokenParsed as any)?.preferred_username as string | undefined

  return (
    <header style={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between', padding: '12px 24px', borderBottom: '1px solid #eee' }}>
      <h1 style={{ margin: 0, fontSize: 20 }}><Link to="/" style={{ textDecoration: 'none', color: 'inherit' }}>Event Ticket Platform</Link></h1>
      <nav style={{ display: 'flex', gap: 12, alignItems: 'center' }}>
        {isOrganizer && <Link to="/organizer">Organizer</Link>}
        {isStaff && <Link to="/staff/validate">Staff</Link>}
        {authenticated ? (
          <>
            <span style={{ marginRight: 12 }}>Hello{username ? `, ${username}` : ''}</span>
            <button onClick={logout}>Logout</button>
          </>
        ) : (
          <button onClick={login}>Login</button>
        )}
      </nav>
    </header>
  )
}
