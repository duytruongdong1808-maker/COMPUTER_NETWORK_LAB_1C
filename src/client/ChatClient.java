package client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ChatClient {
    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 1234;

    public static void main(String[] args) {
        System.out.println("Client dang ket noi toi " + SERVER_HOST + ":" + SERVER_PORT + "...");

        // Tao socket de ket noi toi chat server.
        try (Socket socket = new Socket(SERVER_HOST, SERVER_PORT);
             BufferedReader socketReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter socketWriter = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader consoleReader = new BufferedReader(new InputStreamReader(System.in))) {

            System.out.println("Da ket noi den server.");

            // Thread phu chi dung de nhan tin nhan tu server.
            // Nho vay client van co the nhap tin nhan moi trong luc dang nhan du lieu.
            Thread receiveThread = new Thread(() -> receiveMessages(socketReader, "Server"), "client-receive-thread");
            receiveThread.start();

            // Thread chinh doc tin nhan tu ban phim va gui den server.
            while (true) {
                String message = consoleReader.readLine();

                if (message == null) {
                    break;
                }

                socketWriter.println(message);

                if ("exit".equalsIgnoreCase(message.trim())) {
                    break;
                }
            }

            try {
                receiveThread.join(500);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        } catch (IOException exception) {
            System.out.println("Loi client: " + exception.getMessage());
        }

        System.out.println("Client da dung.");
    }

    private static void receiveMessages(BufferedReader reader, String senderName) {
        try {
            String message;
            while ((message = reader.readLine()) != null) {
                // In ngay tin nhan vua nhan duoc ra man hinh.
                System.out.println(senderName + ": " + message);

                if ("exit".equalsIgnoreCase(message.trim())) {
                    break;
                }
            }
        } catch (IOException exception) {
            System.out.println("Mat ket noi voi " + senderName.toLowerCase() + ".");
        }
    }
}
