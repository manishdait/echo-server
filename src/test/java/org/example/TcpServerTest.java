package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class TcpServerTest {
  static Thread serverThread;

  @BeforeAll()
  static void setup() {
    serverThread = new Thread(() -> TcpServer.init(3000));
    serverThread.start();
  }

  @Test
  void testTcpServer() throws Exception {
    Socket socket = new Socket("localhost", 3000);
    PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
    BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

    out.println("Hello TCP");
    String response = in.readLine();

    Assertions.assertEquals("Hello TCP", response);
    socket.close();
  }
}
