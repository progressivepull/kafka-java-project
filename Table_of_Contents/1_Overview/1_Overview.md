# 1. Overview

Apache Kafka is a distributed event-streaming platform. Java applications commonly use Kafka to publish events to topics and consume those events for processing.

This project contains two Java applications:

- **Producer:** sends ten keyed messages to the Kafka topic `demo_java`.
- **Consumer:** subscribes to `demo_java`, polls Kafka for records, and prints each record's key, value, partition, offset, and timestamp.

The examples assume that Kafka is running on the same Debian machine and is reachable at `localhost:9092`.

### Project settings

| Setting | Value |
|---|---|
| Operating system | Debian Linux |
| Java release | 21 |
| Build tool | Apache Maven |
| Kafka client library | `org.apache.kafka:kafka-clients:3.9.0` |
| Kafka bootstrap address | `localhost:9092` |
| Topic | `demo_java` |
| Topic partitions | 3 |
| Replication factor | 1 |
| Consumer group | `java-consumer-group` |

> **Important:** The Kafka broker must be running before you start either Java application. The address `localhost:9092` must match the broker's configured listener.

# [README](./../../README.md)
