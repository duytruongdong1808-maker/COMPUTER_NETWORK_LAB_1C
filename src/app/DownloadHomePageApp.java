package app;

import client.WebPageDownloader;
import common.AppConfig;
import common.ConsoleHelper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class DownloadHomePageApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String host = args.length > 0
                ? args[0]
                : ConsoleHelper.prompt(scanner, "Nhap host web server", AppConfig.DEFAULT_WEB_HOST);

        String path = args.length > 1
                ? args[1]
                : ConsoleHelper.prompt(scanner, "Nhap duong dan", AppConfig.DEFAULT_WEB_PATH);

        String outputFile = args.length > 2
                ? args[2]
                : ConsoleHelper.prompt(scanner, "Nhap ten file luu homepage", buildDefaultOutputFile(host, path));

        WebPageDownloader downloader = new WebPageDownloader();

        try {
            String homePage = downloader.download(host, AppConfig.DEFAULT_WEB_PORT, path);
            Path outputPath = Path.of(outputFile);

            Files.writeString(outputPath, homePage, StandardCharsets.UTF_8);

            System.out.println("===== HOME PAGE CONTENT =====");
            if (homePage.isBlank()) {
                System.out.println("Khong co noi dung de hien thi. Co the server da redirect sang HTTPS.");
            } else {
                System.out.println(homePage);
            }
            System.out.println("Da luu homepage vao file: " + outputPath.toAbsolutePath());
        } catch (IOException exception) {
            System.out.println("Khong tai duoc homepage: " + exception.getMessage());
        }
    }

    private static String buildDefaultOutputFile(String host, String path) {
        String normalizedHost = host.replaceAll("[^a-zA-Z0-9.-]", "_");
        String normalizedPath = path.replace('/', '_').replace('\\', '_');

        if (normalizedPath.isBlank() || "_".equals(normalizedPath)) {
            return normalizedHost + "-" + AppConfig.DEFAULT_WEB_OUTPUT_FILE;
        }

        return normalizedHost + normalizedPath + ".html";
    }
}
