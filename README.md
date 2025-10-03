# Event Ticket Platform

A comprehensive event ticketing platform built with Spring Boot that allows organizers to create events, attendees to purchase tickets, and staff to validate entries using QR codes.

## Features

- **Event Management**: Create, update, delete, and manage events with multiple ticket types
- **User Roles**: Support for organizers, attendees, and staff with role-based access control
- **Ticket Purchasing**: Secure ticket purchasing with inventory management
- **QR Code Generation**: Automatic QR code generation for tickets
- **Ticket Validation**: Staff can validate tickets using QR codes or manual entry
- **Search**: Full-text search for published events
- **Authentication**: OAuth2/OpenID Connect integration with Keycloak

## Tech Stack

- **Backend**: Spring Boot 3.4.1, Java 17
- **Database**: PostgreSQL with JPA/Hibernate
- **Security**: Spring Security with OAuth2 Resource Server
- **Authentication**: Keycloak
- **QR Code**: ZXing library
- **Build Tool**: Maven
- **Containerization**: Docker & Docker Compose

## Prerequisites

- Java 17 or higher
- Docker and Docker Compose
- Maven 3.6 or higher

## Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd event-ticket-platform
```

### 2. Start Infrastructure Services

Start PostgreSQL, Adminer, and Keycloak using Docker Compose:

```bash
docker-compose up -d
```

This will start:
- **PostgreSQL** on port 5432
- **Adminer** (database management) on port 8888
- **Keycloak** (authentication server) on port 9090

### 3. Configure Keycloak

1. Open Keycloak admin console at `http://localhost:9090`
2. Login with admin credentials:
   - Username: `admin`
   - Password: `admin`

3. Create a new realm:
   - Click "Create Realm"
   - Name: `event-ticket-platform`

4. Create a client:
   - Client ID: `event-ticket-platform-app`
   - Client authentication: Off
   - Valid redirect URIs: `http://localhost:5173`
   - Post logout redirect URIs: `http://localhost:5173`

5. Create roles:
   - `ROLE_ORGANIZER`
   - `ROLE_ATTENDEE`
   - `ROLE_STAFF`

6. Create users:
   - **Organizer user**: `organizer` with role `ROLE_ORGANIZER`
   - **Attendee user**: `attendee` with role `ROLE_ATTENDEE`
   - **Staff user**: `staff` with role `ROLE_STAFF`

### 4. Build and Run the Backend

```bash
# Clean and compile
mvn clean compile

# Run the application
mvn spring-boot:run
```

The backend will be available at `http://localhost:8080`

### 5. Database Access

You can access the database using Adminer:
- URL: `http://localhost:8888`
- System: PostgreSQL
- Server: `db`
- Username: `postgres`
- Password: `changemeinprod!`
- Database: `postgres`

## API Endpoints

### Public Endpoints
- `GET /api/v1/published-events` - List published events
- `GET /api/v1/published-events/{id}` - Get published event details
- `GET /api/v1/published-events?q={search}` - Search published events

### Organizer Endpoints (Requires ROLE_ORGANIZER)
- `POST /api/v1/events` - Create event
- `GET /api/v1/events` - List organizer's events
- `GET /api/v1/events/{id}` - Get event details
- `PUT /api/v1/events/{id}` - Update event
- `DELETE /api/v1/events/{id}` - Delete event

### Ticket Endpoints (Requires Authentication)
- `GET /api/v1/tickets` - List user's tickets
- `GET /api/v1/tickets/{id}` - Get ticket details
- `GET /api/v1/tickets/{id}/qr-codes` - Get ticket QR code
- `POST /api/v1/events/{eventId}/ticket-types/{ticketTypeId}/tickets` - Purchase ticket

### Staff Endpoints (Requires ROLE_STAFF)
- `POST /api/v1/ticket-validations` - Validate tickets

## Project Structure

```
src/main/java/com/devtiro/eventticketplatform/
├── config/                 # Configuration classes
├── domain/
│   ├── entities/           # JPA entities
│   └── enums/             # Enumerations
├── exceptions/            # Custom exceptions
├── repositories/          # Data access layer
├── security/             # Security configurations
├── services/             # Business logic layer
│   ├── dto/              # Service DTOs
│   └── impl/             # Service implementations
└── web/                  # Web layer (controllers, DTOs)
    └── dto/              # Web DTOs
```

## Key Entities

- **User**: Represents all users (organizers, attendees, staff)
- **Event**: Events with details and status
- **TicketType**: Different types of tickets for an event
- **Ticket**: Individual purchased tickets
- **QrCode**: QR codes for ticket validation
- **TicketValidation**: Records of ticket validation attempts

## Security

The application uses JWT-based authentication with role-based access control:

- **Public access**: Published events can be viewed without authentication
- **Organizer role**: Can manage their own events
- **Attendee role**: Can purchase and view tickets
- **Staff role**: Can validate tickets

## Development

### Running Tests

```bash
mvn test
```

### Building for Production

```bash
mvn clean package
```

### Environment Configuration

Key configuration properties in `application.properties`:

```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/postgres
spring.datasource.username=postgres
spring.datasource.password=changemeinprod!

# OAuth2
spring.security.oauth2.resourceserver.jwt.issuer-uri=http://localhost:9090/realms/event-ticket-platform

# JPA
spring.jpa.hibernate.ddl-auto=update
```

## Troubleshooting

### Common Issues

1. **Database connection failed**: Ensure PostgreSQL is running via Docker Compose
2. **Keycloak not accessible**: Check if Keycloak container is running on port 9090
3. **JWT validation errors**: Verify Keycloak realm configuration matches application properties
4. **Compilation errors**: Ensure Java 17+ is being used and run `mvn clean compile`

### Logs

Check application logs for detailed error information:

```bash
docker-compose logs app
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Additional Features (Future Enhancements)

- Email notifications
- Payment integration
- Event analytics dashboard
- Mobile app support
- Advanced reporting
- Multi-language support
- Event categories and tags
- Waitlist management
- Refund processing