package com.finance.service;

import org.springframework.stereotype.Service;

@Service
public class KafkaEventProducer {

    public void publishSuccessEvent(String transactionId) {

        System.out.println("Kafka Event Published : " + transactionId);

    }
}
