package com.example.avro;

import io.confluent.kafka.serializers.KafkaAvroSerializer;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;

import java.util.Properties;

public class Main {

    private static final String DEFAULT_MESSAGE = "hello world";
    private static final String DEFAULT_TOPIC = "avro-messages";
    private static final String DEFAULT_BOOTSTRAP_SERVERS = "localhost:9092";
    private static final String DEFAULT_SCHEMA_REGISTRY_URL = "http://localhost:8081";

    public static void main(String[] args) {
        String message = getMessageFromArgs(args);

        String bootstrapServers = System.getenv().getOrDefault("KAFKA_BOOTSTRAP_SERVERS", DEFAULT_BOOTSTRAP_SERVERS);
        String schemaRegistryUrl = System.getenv().getOrDefault("SCHEMA_REGISTRY_URL", DEFAULT_SCHEMA_REGISTRY_URL);
        String topic = System.getenv().getOrDefault("KAFKA_TOPIC", DEFAULT_TOPIC);

        Properties props = new Properties();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, KafkaAvroSerializer.class.getName());
        props.put("schema.registry.url", schemaRegistryUrl);

        try (KafkaProducer<String, SimpleMessage> producer = new KafkaProducer<>(props);
             KafkaAvroSender sender = new KafkaAvroSender(producer)) {

            System.out.println("Sending message: " + message);
            sender.send(topic, message);
            System.out.println("Message sent successfully to topic: " + topic);
        } catch (Exception e) {
            System.err.println("Error sending message: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }

    public static String getMessageFromArgs(String[] args) {
        if (args.length > 0) {
            return args[0];
        }
        return DEFAULT_MESSAGE;
    }
}
