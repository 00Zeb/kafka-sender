package com.example.avro;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testDefaultMessage() {
        // Given
        String[] args = {};

        // When
        String message = Main.getMessageFromArgs(args);

        // Then
        assertEquals("hello world", message);
    }

    @Test
    void testCustomMessage() {
        // Given
        String[] args = {"custom message"};

        // When
        String message = Main.getMessageFromArgs(args);

        // Then
        assertEquals("custom message", message);
    }

    @Test
    void testMultipleArgsUsesFirst() {
        // Given
        String[] args = {"first", "second"};

        // When
        String message = Main.getMessageFromArgs(args);

        // Then
        assertEquals("first", message);
    }
}
