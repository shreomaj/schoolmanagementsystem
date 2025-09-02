package com.stdmanagment.school.event;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class CourseEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String TOPIC = "course-events";

    public CourseEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishEvent(CourseEvent event) {
        kafkaTemplate.send(TOPIC, event);
        System.out.println(" Published Course Event: " + event.getEventType() + " for course " + event.getCourseId());
    }
}
