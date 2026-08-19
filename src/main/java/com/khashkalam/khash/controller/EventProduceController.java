package com.khashkalam.khash.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.khashkalam.khash.model.OrderEvent;
import com.khashkalam.khash.service.EventProduceService;

@RestController
public class EventProduceController {
    private EventProduceService eventProduceService;

    public EventProduceController(EventProduceService eventProduceService){
        this.eventProduceService = eventProduceService;
    }

    @PostMapping("/produce-event")
    public String produceEvent(@RequestBody OrderEvent orderEvent){
        eventProduceService.produceEvent(orderEvent);
        return "Event produced successfully";
    }
}
