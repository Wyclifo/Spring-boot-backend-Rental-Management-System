package com.example.apartmentmanagement.service.smsservice;

import org.springframework.stereotype.Service;

@Service
public class SmsService {
    public void sendSms(String phone, String message) {

        // 🔥 integrate Africa's Talking / Twilio API here

        System.out.println("SMS to " + phone + ": " + message);
    }
}
