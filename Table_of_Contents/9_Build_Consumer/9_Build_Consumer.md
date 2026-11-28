## 9. Build the Java Consumer

A consumer reads records from Kafka using the `KafkaConsumer` API.

Create `src/main/java/KafkaConsumerExample.java`:

```java
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.StringDeserializer;

import java.time.Duration;
import java.util.Collections;
import java.util.Properties;

public class KafkaConsumerExample {

    public static void main(String[] args) {

        // Step 1: Configure the Kafka consumer.
        Properties properties = new Properties();

        properties.setProperty(
            ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,
            "localhost:9092"
        );

        properties.setProperty(
            ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG,
            StringDeserializer.class.getName()
        );

        properties.setProperty(
            ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG,
            StringDeserializer.class.getName()
        );

        // Consumers with the same group ID share partition assignments.
        properties.setProperty(
            ConsumerConfig.GROUP_ID_CONFIG,
            "java-consumer-group"
        );

        // Used when this group has no valid committed offset.
        properties.setProperty(
            ConsumerConfig.AUTO_OFFSET_RESET_CONFIG,
            "earliest"
        );

        // Automatically commit offsets periodically.
        properties.setProperty(
            ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG,
            "true"
        );

        // Step 2: Create the consumer.
        try (KafkaConsumer<String, String> consumer =
                 new KafkaConsumer<>(properties)) {

            // Step 3: Subscribe to the topic.
            consumer.subscribe(
                Collections.singletonList("demo_java")
            );

            System.out.println(
                "Kafka Consumer started. Waiting for messages..."
            );

            // Step 4: Poll Kafka continuously.
            while (true) {

                ConsumerRecords<String, String> records =
                    consumer.poll(Duration.ofMillis(1000));

                // Step 5: Process each received record.
                for (ConsumerRecord<String, String> record : records) {

                    System.out.println("Key: " + record.key());
                    System.out.println("Value: " + record.value());
                    System.out.println("Partition: " + record.partition());
                    System.out.println("Offset: " + record.offset());
                    System.out.println("Timestamp: " + record.timestamp());
                    System.out.println("-------------------------");
                }
            }

        } catch (Exception e) {
            System.err.println("Kafka Consumer error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
```

### Consumer configuration explained

| Setting | Purpose |
|---|---|
| `bootstrap.servers` | Kafka broker address. |
| `key.deserializer` | Converts key bytes into Java strings. |
| `value.deserializer` | Converts value bytes into Java strings. |
| `group.id` | Identifies the consumer group. |
| `auto.offset.reset=earliest` | Starts at the earliest available record if the group has no valid committed offset. |
| `enable.auto.commit=true` | Enables periodic automatic offset commits. |

### Understanding `poll()`

The consumer calls:

```java
consumer.poll(Duration.ofMillis(1000));
```

This asks Kafka for available records and allows the consumer to participate in group coordination. The returned `ConsumerRecords` collection may contain zero, one, or many records.

### Understanding offsets

A consumer group tracks its reading progress with committed offsets. The `earliest` setting does **not** force the consumer to replay all records every time it starts. It applies when the group does not have a valid committed offset for a partition.

The example runs continuously. Press `Ctrl+C` to stop it.

# [README](./../../README.md)
