package com.pull.progressive.kafka;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.apache.kafka.common.serialization.StringSerializer;

import java.util.Properties;
import java.util.concurrent.Future;

public class Producer {
	
	 public static void main(String[] args) {

	        // Step 1: Configure Kafka Producer
	        Properties properties = new Properties();

	        properties.setProperty(
	            "bootstrap.servers", "localhost:9092"
	        );

	        properties.setProperty(
	            "key.serializer",
	            StringSerializer.class.getName()
	        );

	        properties.setProperty(
	            "value.serializer",
	            StringSerializer.class.getName()
	        );

	        properties.setProperty("acks", "all");

	        // Step 2: Create Kafka Producer
	        try (KafkaProducer<String, String> producer =
	                 new KafkaProducer<>(properties)) {

	            // Step 3: Send 10 messages
	            for (int i = 1; i <= 10; i++) {

	                String key = "key-" + i;
	                String value = "Hello Kafka Message " + i;

	                ProducerRecord<String, String> record =
	                    new ProducerRecord<>(
	                        "demo_java",
	                        key,
	                        value
	                    );

	                // Step 4: Send message and wait for acknowledgment
	                Future<RecordMetadata> future =
	                    producer.send(record);

	                RecordMetadata metadata = future.get();

	                System.out.println(
	                    "Message sent: " + value +
	                    " | Partition: " + metadata.partition() +
	                    " | Offset: " + metadata.offset()
	                );
	            }

	            System.out.println("All messages sent successfully!");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

}
