package tests;

import org.apache.kafka.clients.consumer.Consumer;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.apache.kafka.common.serialization.StringSerializer;
import org.junit.jupiter.api.Test;
import org.testcontainers.kafka.KafkaContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.Duration;
import java.util.Collections;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.assertEquals;


@Testcontainers
public class KafkaTest {

    @Container
    private static final KafkaContainer kafka = new KafkaContainer("apache/kafka-native:3.8.0");

    @Test
    public void testSendAndReceiveMessage() {
        String topic = "test-topic";
        String messageKey = "key1";
        String messageValue = "Hello, Kafka!";

        // Настраиваем и запускаем Продюсера
        Properties producerProp = new Properties();
        producerProp.put("bootstrap.servers", kafka.getBootstrapServers());
        producerProp.put("key.serializer", StringSerializer.class.getName());
        producerProp.put("value.serializer", StringSerializer.class.getName());

        try (Producer<String, String> producer = new KafkaProducer<>(producerProp)) {
            // Отправляем сообщение и ждем подтверждения (.get())
            producer.send(new ProducerRecord<>(topic, messageKey, messageValue)).get();
        } catch (Exception e) {
            throw new RuntimeException("Не удалось отправить сообщение", e);
        }

        // Настраиваем и запускаем Консьюмера
        Properties consumerProp = new Properties();
        consumerProp.put("bootstrap.servers", kafka.getBootstrapServers());
        consumerProp.put("group.id", "test-group");
        consumerProp.put("key.deserializer", StringDeserializer.class.getName());
        consumerProp.put("value.deserializer", StringDeserializer.class.getName());

        // начинаем читать с самого начала, чтобы не пропустить отправленное сообщение
        consumerProp.put("auto.offset.reset", "earliest");

        try (Consumer<String, String> consumer = new KafkaConsumer<>(consumerProp)) {
            // Подписываемся на топик
            consumer.subscribe(Collections.singletonList(topic));

            // Читаем сообщение с таймаутом, чтобы не ждать вечно
            //poll() вернет все новые сообщения, iterator.next() вернет одно
            ConsumerRecord<String, String> record = consumer.poll(Duration.ofSeconds(5)).iterator().next();

            // Проверки
            assertEquals("key1", record.key());
            assertEquals("Hello, Kafka!", record.value());
        }
    }
}
