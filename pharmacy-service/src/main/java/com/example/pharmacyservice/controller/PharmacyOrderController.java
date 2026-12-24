package com.example.pharmacyservice.controller;

import com.example.pharmacyservice.dto.CheckoutRequest;
import com.example.pharmacyservice.event.OrderEvent;
import com.example.pharmacyservice.service.OrderEventProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class PharmacyOrderController {

    private final OrderEventProducerService orderEventProducerService;

    @PostMapping("/checkout")
    public ResponseEntity<OrderEvent> checkout(@RequestBody CheckoutRequest request) {
        OrderEvent event = orderEventProducerService.sendOrderEvent(
                request.getMedicineId(),
                request.getQuantity()
        );

        return ResponseEntity.ok((OrderEvent) Map.of(
                "message", "Gửi thông tin thanh toán thành công",
                "orderId", event.getOrderId(),
                "medicineId", event.getMedicineId(),
                "partitionKey", event.getMedicineId(),
                "topic", "medicine-stock-events"
        ));
    }
}
