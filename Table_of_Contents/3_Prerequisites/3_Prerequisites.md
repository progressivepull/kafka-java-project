## 3. Prerequisites

Install and verify Java 21 and Maven.

### 3.1 Check Java

```bash
java -version
javac -version
echo "$JAVA_HOME"
```

`JAVA_HOME` should point to the JDK directory, not to the `java` executable itself.

Example:

```bash
/usr/lib/jvm/java-21-openjdk-amd64
```

If needed, set it for the current terminal:

```bash
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
export PATH="$JAVA_HOME/bin:$PATH"
```

To make the setting persistent for Bash, add those lines to `~/.bashrc`, then reload it:

```bash
source ~/.bashrc
```

### 3.2 Check Maven

```bash
mvn -version
```

Maven should report its version and the Java version it is using. If Maven reports that `JAVA_HOME` is incorrect, make sure the variable points to the JDK directory, for example `/usr/lib/jvm/java-21-openjdk-amd64`, rather than `/usr/lib/jvm/java-21-openjdk-amd64/bin/java`.

### 3.3 Check Kafka

If Kafka command-line scripts are on your `PATH`, check the available commands:

```bash
which kafka-topics.sh
which kafka-console-consumer.sh
```

If the commands are not found, use the full path to the scripts in your Kafka installation, or add Kafka's `bin` directory to your `PATH`.

Check that the broker is listening on port 9092:

```bash
ss -ltn | grep 9092
```

This checks the local listening socket; it does not by itself prove that Kafka is healthy or that the advertised listener is reachable.

# [README](./../../README.md)
