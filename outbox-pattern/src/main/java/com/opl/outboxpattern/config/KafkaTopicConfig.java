package com.opl.outboxpattern.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic topic(){
        return TopicBuilder.name("duyhieu").partitions(1).build();
    }
    @Bean
    public NewTopic topic1(){
        return TopicBuilder.name("duyhieu1").partitions(1).build();
    }
}
