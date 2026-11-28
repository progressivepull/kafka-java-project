package com.pull.progressive.kafka;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.StringDeserializer;

import java.time.Duration;
import java.util.Collections;
import java.util.Properties;

public class Consumer {
	
	   public static void main(String[] args) {

	        // Step 1: Configure Kafka Consumer
	        Properties properties = new Properties();

	        properties.setProperty(
	            ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,
	            "localhost:9092"
	        );

	        properties.setProperty(
	            ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG,
	            StringDeserializer.class.getName()
	        );

	        properties.setProperty(
	            ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG,
	            StringDeserializer.class.getName()
	        );

	        // Consumer group
	        properties.setProperty(
	            ConsumerConfig.GROUP_ID_CONFIG,
	            "java-consumer-group"
	        );

	        // Read from beginning if no committed offset exists
	        properties.setProperty(
	            ConsumerConfig.AUTO_OFFSET_RESET_CONFIG,
	            "earliest"
	        );

	        // Automatically commit offsets
	        properties.setProperty(
	            ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG,
	            "true"
	        );

	        // Step 2: Create Kafka Consumer
	        try (KafkaConsumer<String, String> consumer =
	                 new KafkaConsumer<>(properties)) {

	            // Step 3: Subscribe to Kafka topic
	            consumer.subscribe(
	                Collections.singletonList("demo_java")
	            );

	            System.out.println(
	                "Kafka Consumer started. Waiting for messages..."
	            );

	            // Step 4: Continuously read messages
	            while (true) {

	                ConsumerRecords<String, String> records =
	                    consumer.poll(Duration.ofMillis(1000));

	                // Step 5: Process messages
	                for (ConsumerRecord<String, String> record : records) {

	                    System.out.println(
	                        "Key: " + record.key()
	                    );

	                    System.out.println(
	                        "Value: " + record.value()
	                    );

	                    System.out.println(
	                        "Partition: " + record.partition()
	                    );

	                    System.out.println(
	                        "Offset: " + record.offset()
	                    );

	                    System.out.println(
	                        "Timestamp: " + record.timestamp()
	                    );

	                    System.out.println("-------------------------");
	                }
	            }

	        } catch (Exception e) {
	            System.err.println(
	                "Kafka Consumer error: " + e.getMessage()
	            );
	            e.printStackTrace();
	        }
	    }

}
