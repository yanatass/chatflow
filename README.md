# chatflow

# ChatFlow

ChatFlow is a backend application for real-time communication,
inspired by Slack.

## Features

- User registration and login
- JWT authentication
- Creating and joining channels
- Real-time channel messages
- Private messages between users
- Online and offline user status
- Message history with pagination
- Channel membership checks
- Docker Compose
- Automated testing with GitHub Actions

## Tech Stack

- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA
- WebSocket and STOMP
- PostgreSQL
- JWT
- Maven
- JUnit and Mockito
- Docker
- GitHub Actions


## REST API

### Users

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/users | Register a user |
| POST | /api/users/login | Log in and get a JWT |

### Channels

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/channels | Get all channels |
| POST | /api/channels | Create a channel |
| POST | /api/channels/{id}/join | Join a channel |

### Messages

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/channels/{id}/messages | Send a message |
| GET | /api/channels/{id}/messages | Get channel history |
| GET | /api/direct-messages/{username} | Get private conversation history |

### Presence

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/presence | Get online users |

Protected endpoints require a JWT in the Authorization header:

```
Authorization: Bearer <token>
```

## WebSocket

ChatFlow uses WebSocket and STOMP to deliver messages without
refreshing the page.

Connection endpoint: `/ws`

| Destination | Description |
|-------------|-------------|
| /app/channels/{id}/messages | Send a channel message |
| /topic/channels/{id} | Receive channel messages |
| /app/direct/messages | Send a private message |
| /user/queue/messages | Receive private messages |
| /topic/presence | Receive online and offline events |
| /user/queue/errors | Receive error messages |

## Testing

The project contains 9 unit tests written using JUnit and Mockito.

They cover user presence, private message sending
and conversation history.

Run the tests:

```bash
mvn test
```

GitHub Actions automatically builds the project and runs the tests
when changes are pushed.

