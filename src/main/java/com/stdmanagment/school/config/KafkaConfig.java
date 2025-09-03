package com.stdmanagment.school.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic enrollmentEventsTopic() {
        return TopicBuilder.name("enrollment-events").build();
    }
    @Bean
    public NewTopic studentEventsTopic() {
        return TopicBuilder.name("student-events").build();
    }

    
}
