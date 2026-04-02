package client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class WebPageDownloader {
    public String download(String host, int port, String path) throws IOException {
        String fixedPath = path.startsWith("/") ? path : "/" + path;
        StringBuilder homePageContent = new StringBuilder();

        // Step 1: tao socket de ket noi toi web server.
        try (Socket socket = new Socket(host, port);
             PrintWriter writer = new PrintWriter(socket.getOutputStream(), true, StandardCharsets.UTF_8);
             BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8))) {

            // Step 2: gui HTTP GET request den server.
            writer.println("GET " + fixedPath + " HTTP/1.1");
            writer.println("Host: " + host);
            writer.println("Connection: close");
            writer.println();

            // Step 3: doc HTTP response tra ve tu server.
            String line;
            boolean chunkedResponse = false;

            while ((line = reader.readLine()) != null) {
                if (line.isEmpty()) {
                    break;
                }

                if (line.toLowerCase().startsWith("transfer-encoding:")
                        && line.toLowerCase().contains("chunked")) {
                    chunkedResponse = true;
                }
            }

            if (chunkedResponse) {
                readChunkedBody(reader, homePageContent);
            } else {
                while ((line = reader.readLine()) != null) {
                    homePageContent.append(line).append(System.lineSeparator());
                }
            }
        }
        // Step 4: dong ket noi. Try-with-resources se tu dong dong socket va stream.

        return homePageContent.toString();
    }

    private void readChunkedBody(BufferedReader reader, StringBuilder content) throws IOException {
        while (true) {
            String chunkSizeLine = reader.readLine();

            if (chunkSizeLine == null) {
                break;
            }

            int semicolonIndex = chunkSizeLine.indexOf(';');
            String sizeText = semicolonIndex >= 0
                    ? chunkSizeLine.substring(0, semicolonIndex).trim()
                    : chunkSizeLine.trim();

            int chunkSize = Integer.parseInt(sizeText, 16);
            if (chunkSize == 0) {
                reader.readLine();
                break;
            }

            char[] chunk = new char[chunkSize];
            int totalRead = 0;

            while (totalRead < chunkSize) {
                int currentRead = reader.read(chunk, totalRead, chunkSize - totalRead);
                if (currentRead == -1) {
                    break;
                }
                totalRead += currentRead;
            }

            content.append(chunk, 0, totalRead);
            reader.readLine();
        }
    }
}
