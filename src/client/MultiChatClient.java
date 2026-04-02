package client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class MultiChatClient {
    private final String host;
    private final int port;
    private final String userName;

    public MultiChatClient(String host, int port, String userName) {
        this.host = host;
        this.port = port;
        this.userName = userName;
    }

    public void start() {
        try (Socket socket = new Socket(host, port);
             BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Da ket noi den server.");
            writer.println(userName);

            Thread listenerThread = new Thread(new ServerListener(reader));
            listenerThread.start();

            System.out.println("Nhap tin nhan. Go /quit de thoat.");
            while (true) {
                String message = scanner.nextLine();
                writer.println(message);

                if ("/quit".equalsIgnoreCase(message.trim())) {
                    break;
                }
            }
        } catch (IOException exception) {
            System.out.println("Khong the ket noi den server: " + exception.getMessage());
        }
    }
}
