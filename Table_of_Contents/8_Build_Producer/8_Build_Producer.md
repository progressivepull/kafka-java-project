# 8. Build the Java Producer

A producer sends records to a Kafka topic using the `KafkaProducer` API.

Create `src/main/java/KafkaProducerExample.java`:

```java
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.apache.kafka.common.serialization.StringSerializer;

import java.util.Properties;
import java.util.concurrent.Future;

public class KafkaProducerExample {

    public static void main(String[] args) {

        // Step 1: Configure the Kafka producer.
        Properties properties = new Properties();

        properties.setProperty(
            "bootstrap.servers",
            "localhost:9092"
        );

        properties.setProperty(
            "key.serializer",
            StringSerializer.class.getName()
        );

        properties.setProperty(
            "value.serializer",
            StringSerializer.class.getName()
        );

        // Ask Kafka to acknowledge the write from all in-sync replicas.
        properties.setProperty("acks", "all");

        // Step 2: Create the producer.
        try (KafkaProducer<String, String> producer =
                 new KafkaProducer<>(properties)) {

            // Step 3: Send ten records.
            for (int i = 1; i <= 10; i++) {

                String key = "key-" + i;
                String value = "Hello Kafka Message " + i;

                ProducerRecord<String, String> record =
                    new ProducerRecord<>(
                        "demo_java",
                        key,
                        value
                    );

                // Step 4: Send and wait for the broker result.
                Future<RecordMetadata> future =
                    producer.send(record);

                RecordMetadata metadata = future.get();

                System.out.println(
                    "Message sent: " + value
                    + " | Partition: " + metadata.partition()
                    + " | Offset: " + metadata.offset()
                );
            }

            System.out.println("All messages sent successfully!");

        } catch (Exception e) {
            System.err.println("Kafka Producer error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
```

### Producer configuration explained

| Setting | Purpose |
|---|---|
| `bootstrap.servers` | Initial Kafka broker address. |
| `key.serializer` | Converts record keys from Java strings to bytes. |
| `value.serializer` | Converts record values from Java strings to bytes. |
| `acks=all` | Waits for acknowledgment from all in-sync replicas. |

The producer uses `producer.send(record)` to send a record. In this example, `future.get()` waits for the send result and makes the returned partition and offset available. This is easy to understand for a learning exercise, although waiting for every record individually reduces the opportunity for batching and throughput.

The `try-with-resources` statement closes the producer when the block finishes.

# [README](./../../README.md)
