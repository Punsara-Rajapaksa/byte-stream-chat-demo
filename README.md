# Java Socket Simple Chat

## Overview
This project is a basic TCP socket chat example in Java.
- `SimpleChatServer` accepts multiple clients
- `SimpleChatClient` sends plain-text messages and receives server echoes

## Requirements
- Java 17+
- Maven 3.8+

## Build
```bash
mvn clean compile
```

## Run
Start server:
```bash
mvn exec:java -Dexec.mainClass=com.portfolio.sockets.simplechat.SimpleChatServer
```

Start client:
```bash
mvn exec:java -Dexec.mainClass=com.portfolio.sockets.simplechat.SimpleChatClient
```

## Notes
- Default port: `5000`
- Type `EXIT` in the client to disconnect cleanly.
