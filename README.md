# Radio Heaven Backend

Spring Boot backend for a podcast-style app that serves songs, sermons, and user authentication.

This project currently includes:
- MySQL persistence with Spring Data JPA
- Firebase-ready authentication for login/logout
- Song CRUD endpoints
- Sermon module with public access endpoints
- Media search and featured content endpoints
- Spring Security configuration for protected routes

## Tech Stack
- Java 21
- Spring Boot 3.5.3
- Spring Web
- Spring Data JPA
- Spring Security
- MySQL
- Firebase Admin SDK
- Maven

## Project Structure

```text
src/main/java/com/radioheaven/radioheaven_backend/
├── auth/
│   ├── AuthController.java
│   ├── LoginRequest.java
│   └── LoginResponse.java
├── config/
│   ├── FirebaseConfig.java
│   └── SecurityConfig.java
├── exception/
│   ├── CustomException.java
│   └── GlobalExceptionHandler.java
├── media/
│   ├── MediaController.java
│   └── MediaSummaryDTO.java
├── security/
│   └── FirebaseAuthenticationFilter.java
├── sermon/
│   ├── Sermon.java
│   ├── SermonController.java
│   ├── SermonDTO.java
│   ├── SermonRepository.java
│   └── SermonService.java
├── song/
│   ├── Song.java
│   ├── SongController.java
│   ├── SongDTO.java
│   ├── SongRepository.java
│   └── SongService.java
├── user/
│   ├── User.java
│   ├── UserRepository.java
│   ├── UserRole.java
│   └── UserService.java
├── RadioheavenBackendApplication.java
└── ...
```

## Local Development Setup

1. Clone the repository.
2. Make sure MySQL is running locally or use Docker Compose.
3. Create the environment file:

```bash
cp .env.example .env
```

4. Update values as needed in `.env`:

```env
DB_HOST=localhost
DB_PORT=3306
DB_USERNAME=root
DB_PASSWORD=password
FIREBASE_KEY_PATH=config/serviceAccountKey.json
```

5. Start MySQL with Docker Compose:

```bash
docker-compose up -d mysql
```

6. Run the application:

```bash
./mvnw spring-boot:run
```

## Docker Setup

A Docker Compose configuration is included for MySQL and the app container.

```bash
docker-compose up --build
```

The app is exposed at:
- http://localhost:8080

The MySQL database is exposed at:
- localhost:3306

## Firebase Setup

The project is prepared to use Firebase Admin SDK for token validation.

For real Firebase auth in local development or production:
- Download the Firebase service account JSON file from Firebase Console
- Save it under `config/serviceAccountKey.json`
- Set the environment variable `FIREBASE_KEY_PATH`

Example:

```bash
mkdir -p config
cp ~/Downloads/your-firebase-key.json config/serviceAccountKey.json
```

If Firebase config is not available, the application can still start in a degraded mode for local development, but the auth APIs will not fully validate tokens until Firebase is configured.

## Security

The app currently allows public access to:
- `/api/public/**`

Protected routes require a valid Bearer token, for example:

```http
Authorization: Bearer <firebase-id-token>
```

## API Endpoints

### Public endpoints

Authentication:
- POST `/api/public/auth/login`

Songs:
- GET `/api/songs/all`
- POST `/api/songs/add`
- PUT `/api/songs/update/{id}`

Sermons:
- GET `/api/public/sermons`
- GET `/api/public/sermons/featured`
- GET `/api/public/sermons/category/{category}`
- GET `/api/public/sermons/{id}`

Media:
- GET `/api/public/media/search?q={query}`
- GET `/api/public/media/featured`

### Authenticated endpoints

- POST `/api/auth/logout`
- GET `/api/auth/me`

## Notes on Current State

This backend is intentionally structured as a foundation for a podcast media platform. It already includes the basic building blocks for:
- songs and sermons
- Firebase-based auth
- media discovery APIs
- admin-ready service and controller layers

The next recommended enhancements are:
- favorites and playlists
- user history and watch progress
- admin CRUD improvements
- AWS S3 or CloudFront for media uploads and streaming
- more advanced search and filtering
- integration tests for auth and content APIs

## Common Commands

Run tests:

```bash
./mvnw test
```

Run app locally:

```bash
./mvnw spring-boot:run
```

Build jar:

```bash
./mvnw clean package
```

## Troubleshooting

If the app fails to start because Firebase credentials are missing:
- make sure `config/serviceAccountKey.json` exists
- or set `FIREBASE_KEY_PATH` to the correct file
- or provide Firebase configuration before production deployment

If MySQL fails to connect:
- check DB credentials in `.env`
- make sure MySQL container is running
- verify the app is using the correct host/port values

## License

This project is for internal and app development use as part of the Radio Heaven backend.
