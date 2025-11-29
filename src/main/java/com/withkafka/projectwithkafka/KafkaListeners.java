package com.withkafka.projectwithkafka;

import org.springframework.stereotype.Component;
import org.springframework.kafka.annotation.KafkaListener;
/**
 * @author pc
 **/
@Component
public class KafkaListeners {
    @KafkaListener(
            topics="myTopic",
            groupId = "GROUPID")
        //this is important especially when we'll scale(if we create more instances of the same application)
        // we'll need a group ID so that all of them listen to the same topic or partition
    void listener(String data){
        System.out.println("Listener received data: " + data );
    }

}
