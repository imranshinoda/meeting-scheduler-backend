# Meeting Room Booking System --- Backend

Spring Boot REST API for authentication, room availability, booking, and
administration.

> **Accuracy note:** This README uses details established during project
> discussions. Exact versions, endpoint inventory, LDAP implementation,
> entity schema, and deployment configuration must be checked against
> the repository. Unknown values are marked **VERIFY** instead of being
> invented.

## 1. Responsibilities

The backend is the authority for:

-   User authentication and JWT creation.
-   LDAP or configured authentication-provider integration.
-   JWT signature/expiry validation on incoming requests.
-   USER/ADMIN authorization.
-   Office and room management.
-   Availability calculation.
-   Booking creation and conflict validation.
-   Booking history, cancellation, and administrative override.
-   Room blocking.
-   Persistence through Spring Data JPA.

MySQL was discussed as the current database, with Oracle also considered
as a target/alternative. **VERIFY** the active datasource profile.

## 2. Technology

-   Java and Spring Boot (**VERIFY versions**)
-   Spring Web / REST controllers
-   Spring Security
-   JWT library (**VERIFY dependency and algorithm**)
-   LDAP integration or mock authentication adapter
-   Spring Data JPA / Hibernate
-   MySQL or configured relational database
-   Maven or Gradle (**VERIFY build tool**)

## 3. Architecture

``` text
React frontend
    |
    | HTTPS + Authorization: Bearer <JWT>
    v
Spring Security filter chain
    |
    +--> CORS
    |
    +--> JwtAuthenticationFilter
    |       |
    |       +--> Extract Bearer token
    |       +--> Validate token
    |       +--> Check expiry via JwtUtil
    |       +--> Set SecurityContext when valid
    |
    v
Authorization rules
    |
    v
REST Controller
    |
    v
Service layer / business rules
    |
    v
Spring Data JPA repositories
    |
    v
Configured relational database
```

## 4. Suggested package structure

Logical structure only; **VERIFY** actual package and class names.

``` text
backend/
└── src/main/
    ├── java/<base-package>/
    │   ├── config/          # SecurityConfig, CorsConfig
    │   ├── controller/      # Auth, Office, Room, Booking, Admin APIs
    │   ├── dto/             # Request/response DTOs
    │   ├── entity/          # JPA entities
    │   ├── exception/       # Exception handling
    │   ├── repository/      # Spring Data repositories
    │   ├── security/        # JwtUtil, JwtAuthenticationFilter
    │   ├── service/         # Authentication and business services
    │   └── <Application>.java
    └── resources/
        ├── application.properties
        ├── application-dev.properties
        └── application-prod.properties
```

## 5. Configuration

Illustrative properties template (property names must be aligned with
the actual code):

``` properties
server.port=8080

spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/meeting_room_db}
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false

app.jwt.secret=${JWT_SECRET}
app.jwt.expiration-ms=${JWT_EXPIRATION_MS}

app.cors.allowed-origin=${FRONTEND_ORIGIN:http://localhost:5173}
```

Environment values commonly required:

  Variable                        Purpose
  ------------------------------- ----------------------------------------------
  `DB_URL`                        JDBC URL
  `DB_USERNAME` / `DB_PASSWORD`   Database credentials
  `JWT_SECRET`                    JWT signing key/secret
  `JWT_EXPIRATION_MS`             Token lifetime if configured in milliseconds
  `FRONTEND_ORIGIN`               Trusted frontend origin
  LDAP URL/base/bind settings     Real LDAP connection, if enabled

**Security:** Do not commit secrets. Use environment variables or a
secrets manager. Confirm the actual property names in the configuration
classes.

## 6. Authentication and LDAP

### Login sequence

``` text
React Login
   |
   | username + password over HTTPS
   v
AuthController
   |
   v
AuthenticationService
   |
   v
LDAP / configured authentication provider
   |
   +--> Development mock adapter
   |          OR
   +--> Real LDAP provider
   |
   v
Credentials validated
   |
   v
Resolve application user and role
   |
   v
JwtUtil creates signed JWT
   |
   v
Return JWT + user information
   |
   v
Frontend AuthContext establishes logged-in state
```

The project discussions described a mock LDAP implementation intended to
be replaceable by a real LDAP provider. **VERIFY** what is currently
implemented. Do not claim real LDAP is active unless the
source/configuration confirms it.

### LDAP design boundary

LDAP operations belong on the backend. The browser must never connect
directly to LDAP or contain bind credentials.

A pluggable design separates authentication logic from its provider:

``` text
AuthenticationService
       |
       v
Authentication adapter/provider
       |
       +--> Mock LDAP adapter (development)
       |
       +--> Real LDAP adapter (deployment)
```

For a real LDAP setup, verify and document privately/configure securely:

-   LDAP server URL and TLS requirements.
-   Base DN and user search filter.
-   Service/bind account and secret source, if used.
-   Attribute mapped to application username/employee ID.
-   LDAP group-to-application-role mapping.
-   Connection timeout and unavailable-directory behavior.

Never publish actual hostnames, DNs, bind passwords, or user data in a
public README.

## 7. JWT creation, filter, and expiry

After successful authentication, the backend signs a JWT. Typical claims
include subject, issued-at, and expiration; role claims may also be
present depending on the implementation. **VERIFY** the actual claim
names and signing algorithm in `JwtUtil`.

### Expiry check discussed for this project

``` java
public boolean isTokenExpired(String token) {
    Date expiration = extractExpiration(token);
    return expiration.before(new Date());
}

public boolean isTokenValid(String token) {
    return !isTokenExpired(token);
}
```

This illustrates the expiry comparison discussed in the project. The
actual implementation should also validate the signature and safely
handle malformed/invalid tokens.

### Request filter flow

``` java
String authHeader = request.getHeader("Authorization");

if (authHeader != null && authHeader.startsWith("Bearer ")) {
    String token = authHeader.substring(7);

    if (jwtUtil.isTokenValid(token)) {
        String username = jwtUtil.extractUsername(token);

        // Load user details and create Authentication.
        // Store it in SecurityContextHolder.
    }
}

filterChain.doFilter(request, response);
```

The actual class discussed was `JwtAuthenticationFilter`; expiry
validation was discussed in `JwtUtil.isTokenExpired()` /
`isTokenValid()`.

### Invalid or expired token

-   The filter must not establish authentication for an invalid/expired
    token.
-   Spring Security then treats the request as unauthenticated.
-   A protected endpoint should return 401.
-   An authenticated user without the required role should receive 403.
-   **VERIFY:** actual exception handlers and response behavior.

For a stateless JWT API, verify that the security configuration uses
`SessionCreationPolicy.STATELESS`.

## 8. Spring Security and CORS

Security configuration should:

1.  Enable CORS integration with Spring Security.
2.  Configure stateless session management for bearer-token
    authentication.
3.  Permit the login endpoint and explicitly public resources.
4.  Require authentication for protected endpoints.
5.  Restrict admin APIs to ADMIN.
6.  Register the JWT filter in the intended filter-chain position.
7.  Configure suitable authentication-entry-point and access-denied
    responses.

A project issue was traced to defining a `CorsConfig` bean without
enabling CORS in the Spring Security filter chain. The discussed fix
was:

``` java
http.cors(Customizer.withDefaults());
```

Illustrative fragment:

``` java
@Bean
SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        .cors(Customizer.withDefaults())
        .csrf(csrf -> csrf.disable())
        .sessionManagement(session ->
            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        );

    // Add endpoint authorization rules.
    // Register JwtAuthenticationFilter at the correct position.

    return http.build();
}
```

This is not a complete copy-ready security configuration. Match it to
the project's Spring Security version and actual endpoint rules.
Configure only trusted CORS origins in production.

## 9. Roles and authorization

Conceptual roles:

-   `USER`: normal room-booking functionality and own booking access.
-   `ADMIN`: office/room administration, booking administration,
    overrides, and room blocking.

  Operation                              USER          ADMIN
  ------------------------------------ ------ --------------
  Authenticate                            Yes            Yes
  View bookable active offices/rooms      Yes            Yes
  Check availability                      Yes            Yes
  Create booking                          Yes   As permitted
  View own bookings                       Yes            Yes
  Manage all offices/rooms                 No            Yes
  Activate/deactivate offices/rooms        No            Yes
  Block a room                             No            Yes
  Override a booking                       No            Yes

**VERIFY** actual controller/method security annotations and whether
admins can perform all user operations. UI visibility is not
authorization; enforce rules on the server.

## 10. Business flows

### Office and room status

-   Admin can create/edit offices and rooms.
-   Both have an `active` flag in the API data discussed.
-   Booking selection should include only active offices and rooms.
-   Admin management must show both active and inactive records.
-   Prefer deactivation over physical deletion where bookings/rooms
    reference records.

Example repository methods (adapt to actual entity relationships):

``` java
List<Office> findByActiveTrue();

List<Room> findByOfficeIdAndActiveTrue(Long officeId);
```

### Availability lookup

The path discussed for availability is:

``` http
GET /api/rooms/{roomId}/available-slots
```

Flow:

``` text
Request roomId + date
       |
       v
Availability controller
       |
       v
Availability service
       |
       +--> Validate room
       +--> Retrieve existing bookings
       +--> Retrieve room blocks
       +--> Calculate available 30-minute slots
       |
       v
Return slots to frontend
```

**VERIFY:** query parameter name, DTO/response shape, and treatment of
inactive rooms.

### Booking creation

``` text
Frontend selects continuous slots
        |
        v
Derive first startTime and final endTime
        |
        v
POST /api/bookings
        |
        v
Controller validates request DTO
        |
        v
Booking service
        |
        +--> Validate user and room
        +--> Validate office/room active status
        +--> Validate date/time
        +--> Re-check booking conflicts
        +--> Check room blocks
        +--> Persist one booking
        |
        v
Return booking response
```

The discussed design sends one overall start/end range, even when the
user selected multiple half-hour slots.

**Concurrency:** Availability can become stale between lookup and
submission. The booking service must re-check conflicts when creating
the booking. Use a suitable transaction and database locking/constraint
strategy. **VERIFY** the actual concurrency implementation before
documenting its guarantees.

### Required booking fields

During frontend integration, validation failed when fields such as
`title`, `organizerName`, `organizerEmail`, and `ldapUserId` were null.
The frontend was updated to pass organizer details from the
authenticated context.

**VERIFY** the exact `CreateBookingRequestDto` fields and validation
annotations.

### Cancellation and override

Status values discussed include:

-   `ACTIVE`
-   `CANCELLED`
-   `OVERRIDDEN`

The discussed `OverrideBookingRequestDto` includes:

-   `bookingId`
-   `adminUserId`
-   `remarks`

Verify whether override updates the existing booking, creates an audit
record, or both. Administrative overrides should retain actor and
remarks for traceability.

### Room blocking

``` text
Admin selects office and room
       |
       v
Enters block date/time/reason
       |
       v
Backend checks admin authorization
       |
       v
Validates room, range, and conflicts
       |
       v
Persists block
```

**VERIFY:** exact block DTO, entity, endpoint, and conflict rules.

## 11. API inventory

Only paths discussed with confidence are shown as known. Fill the
remaining rows from actual controller mappings.

  -------------------------------------------------------------------------------------------
  Purpose                 Method/path                                 Status
  ----------------------- ------------------------------------------- -----------------------
  Available slots         `GET /api/rooms/{roomId}/available-slots`   Discussed; verify query
                                                                      parameter

  Create booking          `POST /api/bookings`                        Discussed

  Login                   TODO                                        Read AuthController

  List offices            TODO                                        Read OfficeController

  List rooms by office    TODO                                        Read RoomController

  User booking history    TODO                                        Read booking controller

  Office CRUD/status      TODO                                        Read admin mappings

  Room CRUD/status        TODO                                        Read admin mappings

  Cancel booking          TODO                                        Read booking mappings

  Override booking        TODO                                        Read admin mappings

  Block room              TODO                                        Read block controller
  -------------------------------------------------------------------------------------------

Do not treat frontend service examples as proof of backend endpoint
mappings.

## 12. Dates, validation, and errors

For a `LocalDate` request parameter using:

``` java
@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
LocalDate date
```

the frontend must send `yyyy-MM-dd`, for example `2026-07-17`.

Recommended HTTP semantics (verify current exception handling):

-   400 --- malformed request / DTO validation failure.
-   401 --- missing, invalid, or expired token.
-   403 --- authenticated user lacks permission.
-   404 --- resource not found.
-   409 --- booking or room-block conflict.
-   500 --- unexpected server error.

Use centralized exception handling if available. Do not expose stack
traces, secrets, or internal details to clients.

## 13. Database

Spring Data JPA/Hibernate is part of the discussed architecture. MySQL
was the current project context; Oracle was also considered.

Domain concepts include Office, Room, Booking, and room block. User/role
persistence depends on the actual implementation.

**VERIFY from entity classes and schema:**

-   Entity/table names and primary-key types.
-   Office-to-room and room-to-booking relationships.
-   Booking status representation.
-   Room-block structure.
-   Unique constraints and indexes.
-   Migration tool (Flyway/Liquibase/none).
-   Active datasource and database version.

For production, prefer versioned schema migrations over relying only on
automatic Hibernate schema updates.

## 14. Run locally

Prerequisites: project-supported JDK, configured database, and Maven or
Gradle. A mock authentication mode or reachable LDAP test environment is
also required.

Configure datasource, JWT, CORS, active profile, and authentication
provider through local environment/configuration.

Maven examples (only if the repository uses Maven):

``` bash
./mvnw clean test
./mvnw spring-boot:run
./mvnw clean package
java -jar target/<application-jar>.jar
```

**VERIFY:** build tool, JDK version, application profile, and exact run
command.

## 15. Production security checklist

-   Use HTTPS.
-   Keep JWT signing material outside source control.
-   Configure intentional token lifetime and validate expiry on every
    protected request.
-   Restrict CORS to trusted origins.
-   Protect database and LDAP credentials with environment
    secrets/secret manager.
-   Enforce role and ownership checks in backend endpoints.
-   Re-check booking conflicts during booking creation.
-   Audit admin overrides and room blocks.
-   Avoid logging passwords, tokens, and sensitive directory
    information.
-   Use database migrations, backups, and least-privilege accounts.
-   For real LDAP, validate TLS certificates and use a least-privilege
    bind account.

## 16. Verify before publishing

-   [ ] Java/Spring Boot versions and build tool.
-   [ ] Exact packages and class names.
-   [ ] Active database, schema, and migration tool.
-   [ ] Mock versus real LDAP implementation.
-   [ ] LDAP attribute and group/role mapping.
-   [ ] Login endpoint and request/response DTO.
-   [ ] JWT library, signing algorithm, claim names, expiry
    configuration.
-   [ ] Security filter order, public routes, role rules, and exception
    handlers.
-   [ ] CORS origins, methods, and headers.
-   [ ] Full endpoint inventory.
-   [ ] Entity relationships and booking concurrency strategy.
-   [ ] Exact cancellation, override, and room-block behavior.
-   [ ] Production deployment and CI/CD process.
