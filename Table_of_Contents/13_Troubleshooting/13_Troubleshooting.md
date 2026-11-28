# 13. Troubleshooting

### 13.1 Connection refused

Example:

```text
Connection to node -1 (localhost/127.0.0.1:9092) could not be established
```

Check that Kafka is running and listening on the configured port:

```bash
ss -ltn | grep 9092
```

Also confirm that the broker listener and advertised listener are appropriate for a client connecting through `localhost:9092`.

### 13.2 Topic does not exist

List topics:

```bash
kafka-topics.sh --bootstrap-server localhost:9092 --list
```

Create the topic if necessary using the command in Section 7.

### 13.3 Maven cannot resolve Kafka dependencies

Check network access and Maven configuration, then try:

```bash
mvn -U clean compile
```

The `-U` option asks Maven to check for updated snapshots and missing releases.

### 13.4 Maven cannot find the main class

Confirm the source files are in:

```text
src/main/java/
```

Confirm that the public class name matches the filename:

- `KafkaProducerExample` → `KafkaProducerExample.java`
- `KafkaConsumerExample` → `KafkaConsumerExample.java`

Then rebuild:

```bash
mvn clean compile
```

Run the exact main class:

```bash
mvn exec:java -Dexec.mainClass=KafkaProducerExample
```

### 13.5 Consumer starts but displays no messages

Check that:

- The producer successfully sent records.
- Producer and consumer use the same topic name.
- Both applications connect to the same Kafka cluster.
- The consumer is subscribed to `demo_java`.
- The consumer group has the expected committed offsets.

Remember that `auto.offset.reset=earliest` applies only when no valid committed offset exists for the group and partition.

### 13.6 Java or Maven environment problem

Check:

```bash
echo "$JAVA_HOME"
which java
which javac
which mvn
mvn -version
```

`JAVA_HOME` should be the JDK installation directory, not the path to the `java` binary.

# [README](./../../README.md)
