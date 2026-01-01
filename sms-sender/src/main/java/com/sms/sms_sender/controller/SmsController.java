package com.sms.sms_sender.controller;

import com.sms.sms_sender.model.SmsEvent;
import com.sms.sms_sender.model.SmsRequest;
import com.sms.sms_sender.service.SmsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/sms")
public class SmsController {

    private final SmsService smsService;

    public SmsController(SmsService smsService) {
        this.smsService = smsService;
    }

    @PostMapping("/send")
    public ResponseEntity<?> send(@RequestBody SmsRequest request) {
        try {
            // Validate input
            if (request.getUserId() == null || request.getMessage() == null) {
                return ResponseEntity.badRequest().body("Missing userId or message");
            }

            SmsEvent event = smsService.processSms(
                    request.getUserId(),
                    request.getMessage()
            );
            
            return ResponseEntity.ok(event); 
        } catch (RuntimeException ex) {
            // If the service throws an exception due to blocking, return 403 Forbidden
            if ("USER_BLOCKED".equals(ex.getMessage())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body("USER BLOCKED");
            }
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + ex.getMessage());
        }
    }
}