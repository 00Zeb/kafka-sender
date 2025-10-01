package com.example.avro;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class KafkaAvroSenderTest {

    @Mock
    private KafkaProducer<String, SimpleMessage> mockProducer;

    private KafkaAvroSender sender;

    @BeforeEach
    void setUp() {
        sender = new KafkaAvroSender(mockProducer);
    }

    @Test
    void testSendMessage() throws Exception {
        // Given
        String message = "test message";
        String topic = "test-topic";

        RecordMetadata metadata = mock(RecordMetadata.class);
        when(mockProducer.send(any(ProducerRecord.class)))
            .thenReturn(CompletableFuture.completedFuture(metadata));

        // When
        sender.send(topic, message);

        // Then
        ArgumentCaptor<ProducerRecord> captor = ArgumentCaptor.forClass(ProducerRecord.class);
        verify(mockProducer).send(captor.capture());

        ProducerRecord<String, SimpleMessage> record = captor.getValue();
        assertEquals(topic, record.topic());
        assertEquals(message, record.value().getContent().toString());
    }

    @Test
    void testClose() {
        // When
        sender.close();

        // Then
        verify(mockProducer).close();
    }
}
