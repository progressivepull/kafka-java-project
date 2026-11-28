## 11. Verify Messages with Kafka Command-Line Tools

You can also read records without using the Java consumer.

Open another terminal and run:

```bash
kafka-console-consumer.sh \
  --bootstrap-server localhost:9092 \
  --topic demo_java \
  --from-beginning \
  --property print.key=true \
  --property key.separator=" : "
```

Example output:

```text
key-1 : Hello Kafka Message 1
key-2 : Hello Kafka Message 2
key-3 : Hello Kafka Message 3
```

`--from-beginning` asks the console consumer to read from the beginning of the available topic data for its consumer group, subject to its offset state and command configuration. For a fresh console-consumer group, this displays existing records from the earliest available offsets.

# [README](./../../README.md)
