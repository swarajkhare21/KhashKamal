package com.khashkalam.khash.model;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class OrderEvent {
    private String orderId;
    private String product;
    private int quantity;
    private double price;

}