package org.example;


import java.util.Objects;

public class Echo {
  public static void main( String[] args ) {
    final int port = 7007; // Since 7 cause permission denied
    final ServerType serverType = resolveServerType(args);

    if (serverType == ServerType.TCP) {
      TcpServer.init(port);
    } else {
      UdpServer.init(port);
    }
  }

  private static ServerType resolveServerType(final String[] args) {
    Objects.requireNonNull(args, "args must not be null");

    if (args.length == 0) {
      return ServerType.UDP;
    }

    final String serverType = args[0];
    if (serverType.equalsIgnoreCase("TCP")) {
      return ServerType.TCP;
    } else if (serverType.equalsIgnoreCase("UDP")) {
      return ServerType.UDP;
    } else {
      throw new IllegalArgumentException("Invalid server type must be 'tcp' or 'udp'");
    }
  }
}
