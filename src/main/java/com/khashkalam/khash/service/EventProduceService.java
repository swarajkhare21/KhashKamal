package com.khashkalam.khash.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.khashkalam.khash.model.OrderEvent;

@Service
public class EventProduceService {
    private KafkaTemplate<String , OrderEvent> kafkaTemplate;
    public EventProduceService(KafkaTemplate<String , OrderEvent> kafkaTemplate){
        this.kafkaTemplate = kafkaTemplate;
    }

    public void produceEvent(OrderEvent orderEvent){
        kafkaTemplate.send("order-topic",orderEvent.getOrderId(), orderEvent);
        System.out.println("Produced event: " + orderEvent.getOrderId());
    }
}
