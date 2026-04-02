package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler extends Thread {
    private final Socket socket;
    private final ChatServer chatServer;
    private final String clientName;

    private BufferedReader reader;
    private PrintWriter writer;

    public ClientHandler(Socket socket, ChatServer chatServer, String clientName) {
        this.socket = socket;
        this.chatServer = chatServer;
        this.clientName = clientName;
    }

    @Override
    public void run() {
        // ClientHandler phu trach doc tin nhan tu 1 client va gui lai cho cac client khac.
        try {
            reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            writer = new PrintWriter(socket.getOutputStream(), true);

            sendMessage("Ban dang ket noi voi ten: " + clientName);
            chatServer.broadcast("[Thong bao] " + clientName + " da tham gia phong chat.");

            String message;
            while ((message = reader.readLine()) != null) {
                if ("exit".equalsIgnoreCase(message.trim())) {
                    break;
                }

                if (!message.trim().isEmpty()) {
                    chatServer.broadcast(clientName + ": " + message);
                }
            }
        } catch (IOException exception) {
            System.out.println("Loi voi " + clientName + ": " + exception.getMessage());
        } finally {
            chatServer.removeClient(this);
            chatServer.broadcast("[Thong bao] " + clientName + " da roi phong chat.");
            closeConnection();
        }
    }

    public void sendMessage(String message) {
        if (writer != null) {
            writer.println(message);
        }
    }

    private void closeConnection() {
        try {
            if (reader != null) {
                reader.close();
            }
            if (writer != null) {
                writer.close();
            }
            socket.close();
        } catch (IOException exception) {
            System.out.println("Khong the dong ket noi cua " + clientName + ".");
        }
    }
}
