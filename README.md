# FlameCord 2.7.1

FlameCord is a Minecraft Java Edition proxy based on Waterfall and BungeeCord. It routes players to backend servers and provides bot traffic filtering, login checks, and connection management. This project reconstructs the Java source, runtime resources, and Maven build from the FlameCord 2.7.1 release JAR.

## Obfuscation and reconstruction

The original JAR retains readable names for key packages, classes, and methods. Examples include `FlameCord`, `CheckManager`, and `PacketsCheck`. The visible symbols suggest limited name obfuscation. The publisher's obfuscation tool and full configuration are unknown.

The reconstruction started by decompiling the JVM classes and checking the output against the original bytecode. Type and control flow corrections made the Java source compilable. Maven restores the dependencies and packages the distribution. Verification covered class interfaces and selected offline behavior. End-to-end testing of live proxy connections and external service interactions is still pending.

## Reconstructed features

- **Proxy and protocol handling** covers connections, login, backend switching, packet encoding and decoding, and Waterfall's administrative commands and plugin modules.
- **Bot and traffic protection** checks connection rates, reconnects, usernames, accounts, latency, chat frequency, and packet anomalies.
- **Pre-login verification** includes a Limbo holding area, CAPTCHA challenges, allowlists, and statistics for blocked connections.
- **Connection source filtering** checks IP addresses, proxy sources, and countries or regions, with optional Linux firewall integration.
- **Server operations** include load balancing, backend failover, maintenance mode, custom server list messages, and player count display.

## Development and build

Open the project root in IntelliJ IDEA, or open the root `pom.xml` as a project. Maven import configures the source roots, resources, and dependencies. Select JDK 21 if IDEA asks for a project SDK. After importing, run the shared **FlameCord Package** configuration or build from the terminal with JDK 21 and Maven 3.9 or later.

```sh
mvn clean package
```

The first build requires access to Maven Central and Mojang's public Maven repository. The main code targets Java 17. The bootstrap class targets Java 11 so it can display a version message on older Java runtimes. Run the packaged JAR with the following command.

```sh
java -jar target/flamecord-2.7.1.jar
```
