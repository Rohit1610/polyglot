package com.sms.sms_sender.service;

import org.springframework.stereotype.Service;

@Service
public class VendorSmsService {

    public String sendSms(String phone, String message) {
        // Mock external SMS provider
        return Math.random() > 0.2 ? "SUCCESS" : "FAIL";
    }
}
