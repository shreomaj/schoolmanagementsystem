package com.stdmanagment.school.event;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class StudentEventProducer {
	
	private static final String TOPIC = "student-events";

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public void publish(StudentEvent event) {
        kafkaTemplate.send(TOPIC, event);
        System.out.println("Published StudentEvent: " + event.getType() + " for student " + event.getStudentId());
    }

}
