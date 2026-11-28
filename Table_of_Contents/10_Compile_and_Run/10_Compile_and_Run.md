# 10. Compile and Run the Applications

Open a terminal in the project directory:

```bash
cd ~/GitHub/kafka-java-project
```

### 10.1 Compile the project

```bash
mvn clean compile
```

`clean` removes previous build output. `compile` compiles the source files into the `target/classes` directory.

### 10.2 Start the consumer first

```bash
mvn exec:java -Dexec.mainClass=KafkaConsumerExample
```

Expected startup message:

```text
Kafka Consumer started. Waiting for messages...
```

The consumer will wait until records are available.

### 10.3 Start the producer in another terminal

```bash
cd ~/GitHub/kafka-java-project

mvn exec:java -Dexec.mainClass=KafkaProducerExample
```

The producer sends ten records. The consumer terminal should display the records it receives.

### Expected producer output

```text
Message sent: Hello Kafka Message 1 | Partition: 0 | Offset: 0
Message sent: Hello Kafka Message 2 | Partition: 2 | Offset: 0
Message sent: Hello Kafka Message 3 | Partition: 1 | Offset: 0
...
All messages sent successfully!
```

### Expected consumer output

```text
Kafka Consumer started. Waiting for messages...

Key: key-1
Value: Hello Kafka Message 1
Partition: 0
Offset: 0
Timestamp: 1795800000000
-------------------------
```

Your actual partition assignments, offsets, timestamps, and record order can differ. The topic may already contain records from an earlier run, and Kafka's partitioning determines where keyed records are written.

# [README](./../../README.md)
