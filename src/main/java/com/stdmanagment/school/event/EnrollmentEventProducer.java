package com.stdmanagment.school.event;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class EnrollmentEventProducer {
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String TOPIC = "student-enrolled";

    public EnrollmentEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishEvent(EnrollmentEvent event) {
        kafkaTemplate.send(TOPIC, event);
        System.out.println("Published Enrollment Event: " + event.getEventType());
    }
}

