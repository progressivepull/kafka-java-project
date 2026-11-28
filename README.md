# kafka-java-project

# Apache Kafka with Java on Debian Linux

A practical guide to building, running, and testing Java Kafka producers and consumers with Maven on Debian.

<img src="README_media/media/image1.png" style="width:6.5in;height:3.0in" />

---

# Table of Contents

1. [Overview](./Table_of_Contents/1_Overview/1_Overview.md)
2. [How Kafka Messaging Works](./Table_of_Contents/2_How_Kafka_Messaging_Works/2_How_Kafka_Messaging_Works.md)
3. [Prerequisites](./Table_of_Contents/3_Prerequisites/3_Prerequisites.md)
4. [Find Java and Kafka Files on Debian](./Table_of_Contents/4_Find_Files/4_Find_Files.md)
5. [Create the Maven Project](./Table_of_Contents/5_Create_Maven/5_Create_Maven.md)
6. [Configure Maven](./Table_of_Contents/6_Configure_Maven/6_Configure_Maven.md)
7. [Create the Kafka Topic](./Table_of_Contents/7_Create_Topic/7_Create_Topic.md)
8. [Build the Java Producer](./Table_of_Contents/8_Build_Producer/8_Build_Producer.md)
9. [Build the Java Consumer](./Table_of_Contents/9_Build_Consumer/9_Build_Consumer.md)
10. [Compile and Run the Applications](./Table_of_Contents/10_Compile_and_Run/10_Compile_and_Run.md)
11. [Verify Messages with Kafka Command-Line Tools](./Table_of_Contents/11_Verify_Messages/11_Verify_Messages.md)
12. [Understand the Producer and Consumer Code](./Table_of_Contents/12_Understand_Code/12_Understand_Code.md)
13. [Troubleshooting](./Table_of_Contents/13_Troubleshooting/13_Troubleshooting.md)
14. [Production Considerations](./Table_of_Contents/14_Production_Considerations/14_Production_Considerations.md)
15. [Quick Command Reference](./Table_of_Contents/15_Command_Reference/15_Command_Reference.md)

# Final Checklist

- [ ] Java 21 is installed and `JAVA_HOME` is correct.
- [ ] Maven is installed and uses Java 21.
- [ ] Kafka broker is running and reachable at `localhost:9092`.
- [ ] Topic `demo_java` exists.
- [ ] `pom.xml` includes the Kafka client dependency.
- [ ] Both Java source files are in `src/main/java`.
- [ ] `mvn clean compile` completes successfully.
- [ ] Consumer starts and subscribes to `demo_java`.
- [ ] Producer sends records successfully.
- [ ] Consumer receives and displays the records.

**Learning outcome:** You have created a Java Kafka producer and consumer, configured them with Maven, sent keyed records to a topic with three partitions, and inspected the records using both Java and Kafka command-line tools.


---