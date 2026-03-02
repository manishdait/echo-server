package org.example;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class UdpServer {
  public static void init(final int port) {
    try {
      DatagramSocket socket = new DatagramSocket(port);
      System.out.println("UDP Echo server listening on: " + port);

      byte[] buffer = new byte[1024];

      while (true) {
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
        socket.receive(packet);

        DatagramPacket response = new DatagramPacket(
          packet.getData(),
          packet.getLength(),
          packet.getAddress(),
          packet.getPort()
        );

        socket.send(response);
      }
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }
}
