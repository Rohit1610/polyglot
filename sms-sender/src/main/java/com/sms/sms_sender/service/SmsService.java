package com.sms.sms_sender.service;

import com.sms.sms_sender.kafka.KafkaProducer;
import com.sms.sms_sender.model.SmsEvent;
import org.springframework.stereotype.Service;

@Service
public class SmsService {

    private final KafkaProducer kafkaProducer;
    private final BlockService blockService;

    public SmsService(KafkaProducer kafkaProducer, BlockService blockService) {
        this.kafkaProducer = kafkaProducer;
        this.blockService = blockService;
    }

    public SmsEvent processSms(String userId, String message) {
        // 1. Check Redis (Source 31 & 47)
        if (blockService.isBlocked(userId)) {
            throw new RuntimeException("USER_BLOCKED");
        }

        // 2. Mock 3rd Party Vendor call (Source 29 & 30)
        // In this exercise, we skip the actual HTTP call and assume SUCCESS
        String status = "SUCCESS"; 

        // 3. Send to Kafka for the GoLang SMS Store (Source 16 & 43)
        SmsEvent event = new SmsEvent(userId, message);
      //  event.setStatus(status);
        kafkaProducer.send(event);

        return event;
    }
}