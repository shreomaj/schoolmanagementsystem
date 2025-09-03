package com.stdmanagment.school.event;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class StudentEventConsumer {

    @KafkaListener(topics = "student-events", groupId = "school-group")
    public void consume(StudentEvent event) {
        System.out.println("Consumed StudentEvent: " 
                + event.getType() + " | StudentId=" + event.getStudentId());
        
        
    }
}
