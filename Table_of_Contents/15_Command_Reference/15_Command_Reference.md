# 15. Quick Command Reference

| Task | Command |
|---|---|
| Check Java | `java -version` |
| Check compiler | `javac -version` |
| Check Maven | `mvn -version` |
| Find Maven projects | `sudo find / -type f -name "pom.xml" 2>/dev/null` |
| Create project folders | `mkdir -p ~/GitHub/kafka-java-project/src/main/java` |
| Compile project | `mvn clean compile` |
| Run producer | `mvn exec:java -Dexec.mainClass=KafkaProducerExample` |
| Run consumer | `mvn exec:java -Dexec.mainClass=KafkaConsumerExample` |
| List Kafka topics | `kafka-topics.sh --bootstrap-server localhost:9092 --list` |
| Describe topic | `kafka-topics.sh --bootstrap-server localhost:9092 --describe --topic demo_java` |
| Read topic from beginning | `kafka-console-consumer.sh --bootstrap-server localhost:9092 --topic demo_java --from-beginning` |
| Stop an application | `Ctrl+C` |

# [README](./../../README.md)