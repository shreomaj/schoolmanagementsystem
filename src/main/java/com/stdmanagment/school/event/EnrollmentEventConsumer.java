package com.stdmanagment.school.event;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class EnrollmentEventConsumer {

    @KafkaListener(topics = "student-enrolled", groupId = "school-group")
    public void consume(EnrollmentEvent event) {
        System.out.println("✅ Consumed Enrollment Event: " + event.getEventType()
                + " for student " + event.getStudentId()
                + " in course " + event.getCourseId());
    }
}
