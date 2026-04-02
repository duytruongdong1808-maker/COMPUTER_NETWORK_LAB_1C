package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class MultiClientHandler implements Runnable {
    private final Socket socket;
    private final MultiChatServer chatServer;

    private PrintWriter writer;
    private String userName;

    public MultiClientHandler(Socket socket, MultiChatServer chatServer) {
        this.socket = socket;
        this.chatServer = chatServer;
    }

    public String getUserName() {
        return userName;
    }

    @Override
    public void run() {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            writer = new PrintWriter(socket.getOutputStream(), true);

            String requestedName = reader.readLine();
            userName = chatServer.reserveUserName(requestedName);

            sendMessage("Ban dang chat voi ten: " + userName);
            chatServer.broadcast("[Thong bao] " + userName + " da tham gia phong chat.");

            String message;
            while ((message = reader.readLine()) != null) {
                if ("/quit".equalsIgnoreCase(message.trim())) {
                    break;
                }

                if (!message.trim().isEmpty()) {
                    chatServer.broadcast(userName + ": " + message);
                }
            }
        } catch (IOException exception) {
            System.out.println("Loi client: " + exception.getMessage());
        } finally {
            chatServer.removeClient(this);

            if (userName != null) {
                chatServer.broadcast("[Thong bao] " + userName + " da roi phong chat.");
            }

            closeSocket();
        }
    }

    public void sendMessage(String message) {
        if (writer != null) {
            writer.println(message);
        }
    }

    private void closeSocket() {
        try {
            socket.close();
        } catch (IOException exception) {
            System.out.println("Khong the dong socket.");
        }
    }
}
