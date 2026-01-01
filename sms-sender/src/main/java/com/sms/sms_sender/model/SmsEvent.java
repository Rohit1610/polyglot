package com.sms.sms_sender.model;

public class SmsEvent {
    private String userId;
    private String message;
    private String phonenumber;

    public SmsEvent() {}

    public SmsEvent(String userId, String message) {
        this.userId = userId;
        this.message = message;
        this.phonenumber=userId;
    }

    public String getUserId() {
        return userId;
    }

    public String getMessage() {
        return message;
    }
    public String getPhonenumber(){
        return phonenumber;
    }
}
