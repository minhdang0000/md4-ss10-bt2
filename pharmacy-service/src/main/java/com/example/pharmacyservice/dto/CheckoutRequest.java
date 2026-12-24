package com.example.pharmacyservice.dto;

import lombok.Data;

@Data
public class CheckoutRequest {

    private String medicineId;
    private Integer quantity;
}