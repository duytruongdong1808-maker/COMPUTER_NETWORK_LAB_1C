package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public class ChatServer {
    private static final int PORT = 1234;

    private final Set<ClientHandler> clients = Collections.synchronizedSet(new HashSet<>());
    private final AtomicInteger clientCounter = new AtomicInteger(1);

    public static void main(String[] args) {
        ChatServer chatServer = new ChatServer();
        chatServer.start();
    }

    public void start() {
        System.out.println("Server dang khoi dong tai port " + PORT + "...");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Dang cho cac client ket noi...");

            // Vong lap accept() chay lien tuc de server luon san sang nhan client moi.
            while (true) {
                Socket socket = serverSocket.accept();
                String clientName = "Client-" + clientCounter.getAndIncrement();

                System.out.println(clientName + " da ket noi.");

                // Moi client can 1 thread rieng de server co the phuc vu nhieu client cung luc.
                // Neu chi dung 1 thread, server se bi chan boi client dang giao tiep hien tai.
                ClientHandler clientHandler = new ClientHandler(socket, this, clientName);
                clients.add(clientHandler);
                clientHandler.start();
            }
        } catch (IOException exception) {
            System.out.println("Loi server: " + exception.getMessage());
        }
    }

    public void broadcast(String message) {
        synchronized (clients) {
            for (ClientHandler client : clients) {
                client.sendMessage(message);
            }
        }
    }

    public void removeClient(ClientHandler clientHandler) {
        clients.remove(clientHandler);
    }
}
