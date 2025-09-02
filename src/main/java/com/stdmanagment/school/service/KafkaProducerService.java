package com.stdmanagment.school.service;


import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String topic;

    public KafkaProducerService(KafkaTemplate<String, Object> kafkaTemplate, org.springframework.core.env.Environment env){
        this.kafkaTemplate = kafkaTemplate;
        this.topic = env.getProperty("kafka.topic", "school-events");
    }

    public void sendEvent(String key, Object payload){
        kafkaTemplate.send(topic, key, payload);
    }
}
