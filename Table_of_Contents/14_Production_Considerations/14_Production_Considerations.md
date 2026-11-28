## 14. Production Considerations

These examples are intended for learning. A production Kafka application needs additional design and operational safeguards.

### 14.1 Producer reliability

- Consider `acks=all` and appropriate topic replication.
- Configure retries and delivery timeouts deliberately.
- Use idempotence where appropriate to reduce duplicate writes caused by retries.
- Avoid waiting synchronously for every message if throughput matters; use callbacks or controlled asynchronous sends.
- Handle send failures and close or flush the producer during shutdown.

### 14.2 Consumer reliability

- Consider disabling automatic commits and committing offsets after successful processing.
- Understand at-least-once processing and the possibility of duplicate processing.
- Make processing idempotent when retries or reprocessing are possible.
- Handle shutdown gracefully so the consumer can leave its group cleanly.
- Monitor consumer lag and processing failures.

### 14.3 Security

For real deployments, configure appropriate authentication and encryption, such as TLS and SASL where required. Do not place credentials directly in source code or commit secrets to Git.

### 14.4 Deployment and operations

- Use multiple brokers and suitable replication for availability.
- Choose partition counts based on throughput and consumer parallelism requirements.
- Monitor broker health, disk usage, under-replicated partitions, and consumer lag.
- Define retention and cleanup policies for each topic.
- Keep Kafka client and broker versions compatible according to the Kafka documentation.

# [README](./../../README.md)
