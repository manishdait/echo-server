# Echo Server (Java)

A simple Echo Server built in Java that implements the Echo Protocol ([RFC 862](https://www.rfc-editor.org/rfc/rfc862)).

**Supports:**
- TCP (default)
- UDP 
- Concurrent connections (TCP)
- Graceful shutdown

### Run
- Build
```bash
./mvnw clean package
```

- Start TCP server (default)
```bash
java -jar java -jar target/echo-server.jar
```

- Start UDP

```bash
java -jar java -jar target/echo-server.jar udp
```

### Test with netcat
```bash
# TCP
nc localhost 7007
Hello TCP

# UDP
nc -u localhost 7007
Hello UDP
```

### Run Test
```
./mvnw test
```