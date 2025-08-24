package com.example.kafka_demo.consumer;

import com.example.kafka_demo.payload.Student;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaConsumer {

   // @KafkaListener(topics="hanazTopic" , groupId = "myGroup" )
    public void consumeMessage(String msg){
        log.info("consuming message "+msg +" from Hanaz topic  ");
    }

    @KafkaListener(topics="hanazTopic" , groupId = "myGroup" )
    public void consumeJsonMsg(Student student){
        log.info("consuming message from student object "+student);
    }
}
