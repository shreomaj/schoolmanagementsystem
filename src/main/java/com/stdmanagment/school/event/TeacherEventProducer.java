package com.stdmanagment.school.event;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class TeacherEventProducer {

    private static final String TOPIC = "teacher-events";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public TeacherEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(TeacherEvent event) {
        // use teacherId or employeeCode as key if you want partitioning by teacher
        String key = event.getTeacherId() != null ? event.getTeacherId().toString() : event.getEmployeeCode();
        kafkaTemplate.send(TOPIC, key, event);
        System.out.println("✅ Published Teacher Event: " + event);
    }
}
