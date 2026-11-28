# 4. Find Java and Kafka Files on Debian

The `find` command can locate source files, Maven projects, and JAR files.

### 4.1 Find Java source files

```bash
sudo find / -type f -name "*.java" 2>/dev/null
```

### 4.2 Find Maven project files

```bash
sudo find / -type f -name "pom.xml" 2>/dev/null
```

### 4.3 Find Gradle project files

```bash
sudo find / -type f -name "build.gradle*" 2>/dev/null
```

### 4.4 Find Kafka Java classes

```bash
sudo find / -type f -name "KafkaProducer.java" 2>/dev/null
sudo find / -type f -name "KafkaConsumer.java" 2>/dev/null
```

These names may refer to source files in a Kafka source checkout. Your application examples use `KafkaProducerExample.java` and `KafkaConsumerExample.java`.

### 4.5 Find JAR files

```bash
sudo find / -type f -name "*.jar" 2>/dev/null
```

A JAR is a Java archive. It may contain compiled classes, libraries, or an application.

> Searching the entire filesystem can take time and may return many results. When possible, search likely directories such as `~/GitHub`, `/usr/share/java`, or your Kafka installation directory first.


# [README](./../../README.md)