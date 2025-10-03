import React from 'react'
import { createBrowserRouter, RouterProvider, Navigate } from 'react-router-dom'
import HomePage from './pages/HomePage'
import OrganizerEventsPage from './pages/organizer/OrganizerEventsPage'
import CreateEventPage from './pages/organizer/CreateEventPage'
import EditEventPage from './pages/organizer/EditEventPage'
import StaffValidatePage from './pages/staff/StaffValidatePage'
import { useKeycloak } from './auth/keycloak'

function RequireRole({ roles, children }: { roles: string[]; children: React.ReactNode }) {
  // Bypass authentication for now - allow all access
  return <>{children}</>
}

export default function Routes() {
  const router = createBrowserRouter([
    { path: '/', element: <HomePage /> },
    {
      path: '/organizer',
      element: (
        <RequireRole roles={["ROLE_ORGANIZER"]}>
          <OrganizerEventsPage />
        </RequireRole>
      ),
    },
    {
      path: '/organizer/new',
      element: (
        <RequireRole roles={["ROLE_ORGANIZER"]}>
          <CreateEventPage />
        </RequireRole>
      ),
    },
    {
      path: '/organizer/events/:eventId',
      element: (
        <RequireRole roles={["ROLE_ORGANIZER"]}>
          <EditEventPage />
        </RequireRole>
      ),
    },
    {
      path: '/staff/validate',
      element: (
        <RequireRole roles={["ROLE_STAFF"]}>
          <StaffValidatePage />
        </RequireRole>
      ),
    },
  ])

  return <RouterProvider router={router} />
}
