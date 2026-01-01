package com.sms.sms_sender.kafka;

import com.sms.sms_sender.model.SmsEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaProducer {

    private final KafkaTemplate<String, SmsEvent> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, SmsEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(SmsEvent event) {
        System.out.println("🚀 Sending to Kafka: " + event.getUserId());
        kafkaTemplate.send("sms-topic", event);
    }
}
