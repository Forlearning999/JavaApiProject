import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) throws IOException {
       HttpServer server = HttpServer.create(new InetSocketAddress(9090), 0);

        // First API
        server.createContext("/api", new MyHandler());

        // Second API
        server.createContext("/hello", new HelloHandler());

        server.setExecutor(null);
        server.start();

        System.out.println("Server started on:");
        System.out.println("http://localhost:8080/api");
        System.out.println("http://localhost:8080/hello");
    }

    // First Handler
    static class MyHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response = "This is running successfully";
            sendResponse(exchange, response);
        }
    }

    // Second Handler (NEW METHOD)
    static class HelloHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response = "Hello from second API";
            sendResponse(exchange, response);
        }
    }

    // Common method (reusable)
    static void sendResponse(HttpExchange exchange, String response) throws IOException {
        exchange.sendResponseHeaders(200, response.length());
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }
}
