package com.withkafka.projectwithkafka;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;

@SpringBootApplication
public class ProjectwithKafkaApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProjectwithKafkaApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunner(KafkaTemplate<String, String> KafkaTemplate) {
        return args -> {
            for(int i=0; i<10; i++) {
                KafkaTemplate.send("myTopic", "Hello World "+ i);
            }

        };

    }

}
