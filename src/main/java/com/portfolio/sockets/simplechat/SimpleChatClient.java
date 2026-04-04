package com.portfolio.sockets.simplechat;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.net.Socket;
import java.util.Scanner;

public class SimpleChatClient {

    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 5000);
             InputStream inputStream = socket.getInputStream();
             OutputStream outputStream = socket.getOutputStream();
             Scanner scanner = new Scanner(System.in)) {
            System.out.println("Connected to the server.");

            // Keep sending messages until the user types EXIT.
            while (true) {
                if (!scanner.hasNextLine()) {
                    System.out.println("Input closed. Disconnecting.");
                    break;
                }
                System.out.print("You: ");
                String message = scanner.nextLine();
                outputStream.write(message.getBytes(StandardCharsets.UTF_8));

                if ("EXIT".equalsIgnoreCase(message.trim())) {
                    System.out.println("Disconnected from server.");
                    break;
                }

                byte[] buffer = new byte[1024];
                int bytesRead = inputStream.read(buffer);
                if (bytesRead == -1) {
                    System.out.println("Server closed the connection.");
                    break;
                }

                String responseMessage = new String(buffer, 0, bytesRead, StandardCharsets.UTF_8);
                System.out.println("Server: " + responseMessage);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
