package com.withkafka.projectwithkafka.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.internals.Topic;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

/**
 * @author pc
 **/
@Configuration
public class KafkaTopicConfig {
    public NewTopic myTopic(){
        return TopicBuilder.name("mytopic").build();
    }
}
