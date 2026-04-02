package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class MultiChatServer {
    private final int port;
    private final Set<MultiClientHandler> clients = Collections.synchronizedSet(new HashSet<>());
    private final Set<String> reservedUserNames = new HashSet<>();

    public MultiChatServer(int port) {
        this.port = port;
    }

    public void start() {
        System.out.println("Chat server dang chay tai cong " + port);

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            while (true) {
                Socket socket = serverSocket.accept();
                MultiClientHandler clientHandler = new MultiClientHandler(socket, this);
                clients.add(clientHandler);

                Thread clientThread = new Thread(clientHandler);
                clientThread.start();
            }
        } catch (IOException exception) {
            System.out.println("Loi server: " + exception.getMessage());
        }
    }

    public synchronized String reserveUserName(String requestedName) {
        String baseName = requestedName == null || requestedName.trim().isEmpty()
                ? "Guest"
                : requestedName.trim();

        String candidate = baseName;
        int count = 1;

        while (isUserNameUsed(candidate)) {
            candidate = baseName + "_" + count;
            count++;
        }

        reservedUserNames.add(candidate.toLowerCase());
        return candidate;
    }

    private boolean isUserNameUsed(String userName) {
        return reservedUserNames.contains(userName.toLowerCase());
    }

    public void broadcast(String message) {
        synchronized (clients) {
            for (MultiClientHandler client : clients) {
                client.sendMessage(message);
            }
        }
    }

    public void removeClient(MultiClientHandler clientHandler) {
        clients.remove(clientHandler);

        if (clientHandler.getUserName() != null) {
            reservedUserNames.remove(clientHandler.getUserName().toLowerCase());
        }
    }
}
