package app;

import client.MultiChatClient;
import common.AppConfig;
import common.ConsoleHelper;

import java.util.Scanner;

public class ChatClientApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String host = args.length > 0
                ? args[0]
                : ConsoleHelper.prompt(scanner, "Nhap host server", AppConfig.DEFAULT_CHAT_HOST);

        int port = args.length > 1
                ? Integer.parseInt(args[1])
                : ConsoleHelper.promptInt(scanner, "Nhap cong server", AppConfig.DEFAULT_CHAT_PORT);

        String userName = args.length > 2
                ? args[2]
                : ConsoleHelper.prompt(scanner, "Nhap ten cua ban", "User");

        MultiChatClient chatClient = new MultiChatClient(host, port, userName);
        chatClient.start();
    }
}
