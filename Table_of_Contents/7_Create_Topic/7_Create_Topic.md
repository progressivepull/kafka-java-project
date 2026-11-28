# 7. Create the Kafka Topic

Make sure the Kafka broker is running. Create a topic named `demo_java` with three partitions and a replication factor of one:

```bash
kafka-topics.sh \
  --bootstrap-server localhost:9092 \
  --create \
  --topic demo_java \
  --partitions 3 \
  --replication-factor 1
```

### 7.1 Describe the topic

```bash
kafka-topics.sh \
  --bootstrap-server localhost:9092 \
  --describe \
  --topic demo_java
```

### 7.2 List topics

```bash
kafka-topics.sh --bootstrap-server localhost:9092 --list
```

### What do three partitions mean?

Kafka can distribute records across the topic's three partitions. A partition is also the unit of parallelism for a consumer group: within one consumer group, a partition is assigned to at most one consumer at a time.

A replication factor of `1` means each partition has one replica. This is suitable for a local learning environment, but it does not provide replica redundancy.

# [README](./../../README.md)
