
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class Server {

    public static void main(String[] args) throws IOException {

        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));

HttpServer server = HttpServer.create(
    new InetSocketAddress(port), 0
);

        CurrencyConverter converter = new CurrencyConverter();

        // Handle currency conversion requests
        server.createContext("/convert", exchange -> {

            try {
                Map<String, String> params =
                    getParameters(exchange.getRequestURI().getRawQuery());

                double amount = Double.parseDouble(params.get("amount"));
                String from = params.get("from");
                String to = params.get("to");

                if (amount < 0) {
                    throw new IllegalArgumentException("Amount cannot be negative");
                }

                double result = converter.convert(amount, from, to);

                String response = String.format(
                    Locale.US,
                    "{\"result\":%.2f,\"currency\":\"%s\"}",
                    result, to
                );

                sendResponse(exchange, 200, response);

            } catch (Exception e) {

                String response = "{\"error\":\""
                    + e.getMessage().replace("\"", "'") + "\"}";

                sendResponse(exchange, 400, response);
            }
        });

        // Display the website
        server.createContext("/", exchange -> {

            String path = exchange.getRequestURI().getPath();

            if (path.equals("/")) {
                path = "/index.html";
            }

            Path file = Paths.get("web" + path).normalize();

            if (!file.startsWith(Paths.get("web").toAbsolutePath().normalize())
                    && !file.startsWith(Paths.get("web").normalize())) {
                sendResponse(exchange, 403, "Forbidden");
                return;
            }

            try {
                byte[] content = Files.readAllBytes(file);

                String type = "text/plain";

                if (path.endsWith(".html")) {
                    type = "text/html";
                } else if (path.endsWith(".css")) {
                    type = "text/css";
                } else if (path.endsWith(".js")) {
                    type = "application/javascript";
                }

                exchange.getResponseHeaders().set(
                    "Content-Type", type + "; charset=UTF-8"
                );

                exchange.sendResponseHeaders(200, content.length);
                exchange.getResponseBody().write(content);
                exchange.close();

            } catch (IOException e) {
                sendResponse(exchange, 404, "File not found");
            }
        });

        server.start();

        System.out.println("================================");
        System.out.println("CURRENCY CONVERTER WEB SERVER");
        System.out.println("================================");
        System.out.println("Server running at:");
        System.out.println("http://localhost:8080");
        System.out.println("Press Ctrl + C to stop the server.");
    }

    // Read parameters sent by the website
    private static Map<String, String> getParameters(String query) {

        Map<String, String> params = new HashMap<>();

        if (query != null) {
            for (String pair : query.split("&")) {

                String[] parts = pair.split("=", 2);

                if (parts.length == 2) {
                    params.put(
                        URLDecoder.decode(parts[0], StandardCharsets.UTF_8),
                        URLDecoder.decode(parts[1], StandardCharsets.UTF_8)
                    );
                }
            }
        }

        return params;
    }

    // Send response to the website
    private static void sendResponse(
        HttpExchange exchange, int status, String response
    ) throws IOException {

        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().set(
            "Content-Type", "application/json; charset=UTF-8"
        );

        exchange.sendResponseHeaders(status, bytes.length);
        exchange.getResponseBody().write(bytes);
        exchange.close();
    }
}
