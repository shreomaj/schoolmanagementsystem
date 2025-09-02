package com.stdmanagment.school.event;

import org.springframework.kafka.annotation.KafkaListener;

public class TeacherEventConsumer {

	@KafkaListener(topics = "teacher-events", groupId = "school-teacher-consumers")
    public void onMessage(String message) {
        // message is a JSON string of TeacherEvent
        // you can deserialize it or pass along to an audit service
        System.out.println("Received teacher-event: " + message);
        // Example: deserialize if needed
        // TeacherEvent event = new ObjectMapper().readValue(message, TeacherEvent.class);
        // handle event (audit, update caches, notify, etc.)
    }
}
