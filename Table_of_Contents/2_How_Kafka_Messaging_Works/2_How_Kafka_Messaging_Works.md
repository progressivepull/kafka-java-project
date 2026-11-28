# 2. How Kafka Messaging Works

A Kafka producer writes records to a topic. Kafka stores those records in topic partitions. A consumer reads records from the topic.

```text
+----------------------+          +-----------------------------+
| Java Producer        |          | Kafka Broker                |
|                      |          |                             |
| KafkaProducer API    | -------> | Topic: demo_java            |
|                      |          |                             |
| Sends key/value      |          |  Partition 0                |
| records               |          |  Partition 1                |
+----------------------+          |  Partition 2                |
                                  +--------------+--------------+
                                                 |
                                                 v
                                  +-----------------------------+
                                  | Java Consumer               |
                                  |                             |
                                  | KafkaConsumer API           |
                                  | poll()                      |
                                  | Processes records           |
                                  +-----------------------------+
```

### Important Kafka terms

| Term | Explanation |
|---|---|
| Producer | Application that publishes records to Kafka. |
| Consumer | Application that reads records from Kafka. |
| Broker | Kafka server that stores and serves records. |
| Topic | Named stream or category of records. |
| Partition | Ordered, append-only log within a topic. |
| Record | A message that can contain a key, value, timestamp, and headers. |
| Offset | Position of a record within a partition. |
| Consumer group | Consumers cooperating to read a topic. |
| Bootstrap server | Initial broker address used by a client to connect to the cluster. |
| Serializer | Converts an application object into bytes for sending. |
| Deserializer | Converts received bytes back into an application object. |

### Partitions and offsets

A topic can have multiple partitions. Kafka assigns each record to one partition. An offset identifies a record's position within that partition.

Offsets are **partition-specific**, not global topic-wide numbers. For example, Partition 0 and Partition 1 can both contain a record with offset `0`.

Records with the same key are normally routed to the same partition when the default key-based partitioning behavior is used. The example producer uses keys such as `key-1` and `key-2`.

# [README](./../../README.md)
