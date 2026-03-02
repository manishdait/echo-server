package org.example;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Objects;

public class TcpServer {
  public static void init(final int port) {
    try (ServerSocket server = new ServerSocket(port)) {
      System.out.println("TCP Echo server listening on: " + port);

      Runtime.getRuntime().addShutdownHook(new Thread(() -> {
        System.out.println("Shutting down server...");
        try {
          server.close();
        } catch (IOException ignore) {}

        System.out.println("Server stopped");
      }));

      while (true) {
        Socket socket = server.accept();
        new Thread(() -> handleSocket(socket)).start();
      }
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  private static void handleSocket(final Socket socket) {
    Objects.requireNonNull(socket, "socket must not be null");

    try (
      InputStream in = socket.getInputStream();
      OutputStream out = socket.getOutputStream();
    ) {
      System.out.println("Accepted connection from: " + socket.getInetAddress().getHostAddress() + " " + socket.getPort());

      byte[] buffer = new byte[1024];
      int bytesRead;

      while ((bytesRead = in.read(buffer)) != -1) {
        out.write(buffer, 0, bytesRead);
        out.flush();
      }
    } catch (IOException ignore) {
    } finally {
      try {
        socket.close();
        System.out.println("Client Disconnected");
      } catch (Exception ignore) {}
    }
  }
}
