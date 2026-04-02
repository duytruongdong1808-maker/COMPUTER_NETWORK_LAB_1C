# Socket Programming in Java - Chat Application Lab

This is a simple, pure Java project designed for a university networking lab. The code is intentionally straightforward, easy to read, and easy to run.

## Project Structure

```text
Lab_1c/
|-- .gitignore
|-- README.md
`-- src/
    |-- app/
    |   |-- ChatClientApp.java
    |   |-- ChatServerApp.java
    |   `-- DownloadHomePageApp.java
    |-- client/
    |   |-- ChatClient.java
    |   |-- MultiChatClient.java
    |   |-- ServerListener.java
    |   `-- WebPageDownloader.java
    |-- common/
    |   |-- AppConfig.java
    |   `-- ConsoleHelper.java
    `-- server/
        |-- ClientHandler.java
        |-- ChatServer.java
        |-- MultiChatServer.java
        `-- MultiClientHandler.java
```

## Objectives

1. Exercise 1: Connect to a web server and download the home page.
2. Exercise 2: Build a simple client-server chat application.
3. Exercise 3: Use multithreading to allow multiple users to chat at the same time.

## Exercise 1

Main class:

- `app.DownloadHomePageApp`

Features:

- Create a connection using `java.net.Socket`
- Send an HTTP `GET` request to a web server
- Receive the response from the server
- Print the home page content to the console
- Save the downloaded home page to a local `.html` file

Suggested test hosts:

- `example.com`
- `google.com`

Notes:

- `example.com` is usually easier to test because it returns HTML content directly over port `80`.
- `google.com` may return a redirect to HTTPS, so the body content can be short or limited.

## Running in IntelliJ IDEA or VS Code

1. Open the `Lab_1c` project folder.
2. If your IDE asks, mark the `src` folder as a source folder.
3. Run the correct `main` class for each exercise:
   - `app.DownloadHomePageApp` for Exercise 1
   - `server.ChatServer` and `client.ChatClient` for Exercise 2
   - `app.ChatServerApp` and `app.ChatClientApp` for Exercise 3

## Run Exercise 1 in Terminal

Compile:

```powershell
javac -d out src\common\*.java src\client\WebPageDownloader.java src\app\DownloadHomePageApp.java
```

Run with `example.com`:

```powershell
java -cp out app.DownloadHomePageApp example.com / example-homepage.html
```

Run with `google.com`:

```powershell
java -cp out app.DownloadHomePageApp google.com / google-homepage.html
```

## Exercise 2

Main classes:

- `server.ChatServer`
- `client.ChatClient`

Features:

- The server opens a `ServerSocket` on port `1234`
- The client connects to `localhost:1234`
- The server uses multithreading so multiple clients can connect at the same time
- Each client is handled by a separate `ClientHandler`
- Clients send and receive messages through the console
- Type `exit` to end the chat

## Run Exercise 2 in Terminal

Compile the entire project:

```powershell
javac -d out src\common\*.java src\client\*.java src\server\*.java src\app\*.java
```

Start the server first:

```powershell
java -cp out server.ChatServer
```

Open another terminal window and run the client:

```powershell
java -cp out client.ChatClient
```

To test with multiple clients:

1. Keep `server.ChatServer` running.
2. Open two or more terminal windows.
3. Run `java -cp out client.ChatClient` in each terminal.

## Exercise 3

Main classes:

- `app.ChatServerApp`
- `app.ChatClientApp`

Features:

- The server starts on the configured chat port
- Multiple clients can join the same chat room
- Each client enters a username before chatting
- Type `/quit` to leave the chat

## Suggested Steps to Run Exercise 3

1. Compile the entire project:

```powershell
javac -d out src\common\*.java src\client\*.java src\server\*.java src\app\*.java
```

2. Start the server:

```powershell
java -cp out app.ChatServerApp
```

3. Open two or more different terminal windows.

4. Run a client in each terminal:

```powershell
java -cp out app.ChatClientApp
```

5. Enter the server host, port, and your username, then start chatting.

6. Type `/quit` to exit a client.

## Quick Example for Exercise 3

Server:

```powershell
java -cp out app.ChatServerApp 5000
```

Client 1:

```powershell
java -cp out app.ChatClientApp localhost 5000 Alice
```

Client 2:

```powershell
java -cp out app.ChatClientApp localhost 5000 Bob
```
