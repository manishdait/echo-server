package org.example;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class UdpServerTest {
  static Thread serverThread;

  @BeforeAll
  static void setup() {
    serverThread = new Thread(() -> UdpServer.init(3000));
    serverThread.start();
  }

  @Test
  void testUdpServer() throws Exception {
    DatagramSocket socket = new DatagramSocket();
    byte[] bytes = "Hello UDP".getBytes();

    DatagramPacket sendPacket =
        new DatagramPacket(bytes, bytes.length, InetAddress.getByName("localhost"), 3000);
    socket.send(sendPacket);

    byte[] bytes2 = new byte[1024];

    DatagramPacket receivePacket = new DatagramPacket(bytes2, bytes2.length);
    socket.receive(receivePacket);

    String response = new String(receivePacket.getData(), 0, receivePacket.getLength());
    Assertions.assertEquals("Hello UDP", response);

    socket.close();
  }
}
