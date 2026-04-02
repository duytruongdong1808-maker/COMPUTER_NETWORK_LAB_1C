package app;

import common.AppConfig;
import common.ConsoleHelper;
import server.MultiChatServer;

import java.util.Scanner;

public class ChatServerApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int port = args.length > 0
                ? Integer.parseInt(args[0])
                : ConsoleHelper.promptInt(scanner, "Nhap cong server", AppConfig.DEFAULT_CHAT_PORT);

        MultiChatServer chatServer = new MultiChatServer(port);
        chatServer.start();
    }
}
