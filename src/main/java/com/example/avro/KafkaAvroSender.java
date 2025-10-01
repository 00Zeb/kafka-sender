package com.example.avro;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;

public class KafkaAvroSender implements AutoCloseable {

    private final KafkaProducer<String, SimpleMessage> producer;

    public KafkaAvroSender(KafkaProducer<String, SimpleMessage> producer) {
        this.producer = producer;
    }

    public void send(String topic, String messageContent) {
        SimpleMessage message = SimpleMessage.newBuilder()
            .setContent(messageContent)
            .build();

        ProducerRecord<String, SimpleMessage> record = new ProducerRecord<>(topic, message);
        producer.send(record);
    }

    @Override
    public void close() {
        producer.close();
    }
}
