# 5. Create the Maven Project

Create a project directory and Java source directory:

```bash
mkdir -p ~/GitHub/kafka-java-project/src/main/java
cd ~/GitHub/kafka-java-project
```

The project will contain both the producer and consumer classes.

```text
kafka-java-project/
├── pom.xml
└── src/
    └── main/
        └── java/
            ├── KafkaProducerExample.java
            └── KafkaConsumerExample.java
```

The examples use the default Java package to keep the first exercise simple. In a larger project, use a named package such as `com.example.kafka` and place the source files in the matching directory.

# [README](./../../README.md)
