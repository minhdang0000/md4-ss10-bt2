package com.example.pharmacyservice.service;

import com.example.pharmacyservice.event.OrderEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderEventProducerService {

    private static final String TOPIC_NAME = "medicine-stock-events";

    private final KafkaTemplate<String, OrderEvent> orderEventKafkaTemplate;

    public OrderEvent sendOrderEvent(String medicineId, Integer quantity) {
        OrderEvent event = OrderEvent.builder()
                .orderId(UUID.randomUUID().toString())
                .medicineId(medicineId)
                .quantity(quantity)
                .timestamp(Instant.now())
                .build();

        orderEventKafkaTemplate.send(TOPIC_NAME, event.getMedicineId(), event);
        return event;
    }
}
