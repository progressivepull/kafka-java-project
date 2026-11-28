# 12. Understand the Producer and Consumer Code

### Producer flow

1. Create a `Properties` object.
2. Configure the broker address and serializers.
3. Create a `KafkaProducer`.
4. Build a `ProducerRecord` with a topic, key, and value.
5. Send the record.
6. Read the returned metadata, including partition and offset.
7. Close the producer.

### Consumer flow

1. Create a `Properties` object.
2. Configure the broker address and deserializers.
3. Set the consumer group ID and offset behavior.
4. Create a `KafkaConsumer`.
5. Subscribe to the topic.
6. Call `poll()` repeatedly.
7. Process the records returned by Kafka.
8. Close the consumer when the application shuts down.

### Producer versus consumer

| Producer | Consumer |
|---|---|
| Publishes records | Reads records |
| Uses `KafkaProducer` | Uses `KafkaConsumer` |
| Uses serializers | Uses deserializers |
| Calls `send()` | Calls `poll()` |
| Receives record metadata | Receives records and their metadata |
| Writes to a topic | Subscribes to a topic |

### Record structure

A Kafka record can include:

- **Key:** optional identifier used by partitioning and application logic.
- **Value:** the message payload.
- **Topic:** destination stream.
- **Partition:** partition that stores the record.
- **Offset:** record position within that partition.
- **Timestamp:** record timestamp.
- **Headers:** optional metadata key/value pairs.

# [README](./../../README.md)