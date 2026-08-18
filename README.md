# Riwi LAN Chat

Ejemplo académico de chat interno para una red local, desarrollado con Java 17.

## Qué practica

- Programación Orientada a Objetos.
- Arquitectura por capas en el servidor.
- MVC en el cliente Swing.
- Interfaces como contratos.
- JDBC con H2.
- Sockets TCP y concurrencia básica.
- Excepciones de negocio.
- Repository, Factory, Strategy y Observer.

## Alcance intencionalmente sencillo

- Registro e inicio de sesión.
- Chat público general.
- Lista de usuarios conectados.
- Historial de los últimos 50 mensajes.
- Persistencia de usuarios y mensajes.
- Varios clientes conectados al mismo servidor.

No incluye archivos, imágenes, audio, videollamadas, mensajes privados ni cifrado avanzado.

## Ejecutar

1. Compilar:

```bash
mvn clean test package
```

2. Iniciar el servidor:

```bash
mvn exec:java -Dexec.mainClass="com.riwi.chat.server.ServerMain"
```

3. Iniciar uno o varios clientes en otras terminales:

```bash
mvn exec:java -Dexec.mainClass="com.riwi.chat.client.ClientMain"
```

Para usar otros computadores de la red, cambia `SERVER_HOST` en `ClientMain`
por la IP local del computador servidor.

## Estructura

```text
shared/                 DTOs y protocolo JSON
server/domain/          Entidades, contratos y excepciones
server/application/     Casos de uso
server/infrastructure/  JDBC, seguridad y sockets
client/model/           Estado de presentación
client/view/            Swing
client/controller/      Controlador MVC
client/network/         Comunicación y Observer
```

## Patrones

- **Repository:** `UserRepository` y `MessageRepository`.
- **Strategy:** `PasswordEncoder`.
- **Factory:** `RequestHandlerFactory`.
- **Observer:** `ChatEventListener`.
- **MVC:** `ChatModel`, `ChatView`, `ChatController`.

## Preparación para Spring Boot

`ServerMain` hace la inyección manual que posteriormente haría Spring.
Los servicios podrían convertirse en `@Service`, los repositorios en
`@Repository` o Spring Data y los handlers de red en controladores REST
o WebSocket.
# CHAT-JAVA git init git add. git commit -m first commit git branch -M main git remote add origin https://github.com/JavierArizaRiwi/CHAT-JAVA.git git push -u origin main
# CHAT-JAVA
