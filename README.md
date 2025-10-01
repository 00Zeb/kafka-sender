# Avro Kafka Sender

A Java 21 application that sends Avro-serialized messages to Apache Kafka.

## Features

- Java 21
- Apache Kafka client with Avro serialization
- Maven wrapper for easy building
- Executable JAR with all dependencies included
- Test-driven development approach
- Configurable via environment variables

## Project Structure

```
.
├── pom.xml                          # Maven configuration
├── mvnw / mvnw.cmd                  # Maven wrapper scripts
├── src/
│   ├── main/
│   │   ├── avro/
│   │   │   └── message.avsc         # Avro schema definition
│   │   └── java/
│   │       └── com/example/avro/
│   │           ├── KafkaAvroSender.java  # Kafka producer wrapper
│   │           └── Main.java             # Application entry point
│   └── test/
│       └── java/
│           └── com/example/avro/
│               ├── KafkaAvroSenderTest.java
│               └── MainTest.java
└── target/
    └── avro-sender-1.0-SNAPSHOT.jar # Executable JAR (after build)
```

## Avro Schema

The application uses a simple Avro schema defined in `src/main/avro/message.avsc`:

```json
{
  "type": "record",
  "name": "SimpleMessage",
  "namespace": "com.example.avro",
  "fields": [
    {
      "name": "content",
      "type": "string",
      "doc": "The message content"
    }
  ]
}
```

## Building

Build the project using Maven wrapper:

```bash
./mvnw clean package
```

This will:
1. Generate Java classes from the Avro schema
2. Compile the source code
3. Run all tests
4. Create an executable JAR with all dependencies at `target/avro-sender-1.0-SNAPSHOT.jar`

## Running

### Default message ("hello world")

```bash
java -jar target/avro-sender-1.0-SNAPSHOT.jar
```

### Custom message

```bash
java -jar target/avro-sender-1.0-SNAPSHOT.jar "your custom message"
```

## Configuration

The application can be configured using environment variables:

| Variable | Default | Description |
|----------|---------|-------------|
| `KAFKA_BOOTSTRAP_SERVERS` | `localhost:9092` | Kafka bootstrap servers |
| `SCHEMA_REGISTRY_URL` | `http://localhost:8081` | Schema Registry URL |
| `KAFKA_TOPIC` | `avro-messages` | Target Kafka topic |

Example:

```bash
export KAFKA_BOOTSTRAP_SERVERS=kafka.example.com:9092
export SCHEMA_REGISTRY_URL=http://schema-registry.example.com:8081
export KAFKA_TOPIC=my-topic
java -jar target/avro-sender-1.0-SNAPSHOT.jar "my message"
```

## Running Tests

```bash
./mvnw test
```

## Requirements

- Java 21 or higher
- Apache Kafka (for actual message sending)
- Confluent Schema Registry (for Avro schema management)

## Dependencies

- Apache Kafka Clients 3.6.1
- Apache Avro 1.11.3
- Confluent Kafka Avro Serializer 7.5.3
- JUnit 5.10.1 (test)
- Mockito 5.8.0 (test)
