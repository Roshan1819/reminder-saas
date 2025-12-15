package com.saas.reminder_saas.service;

import org.springframework.stereotype.Service;

@Service
public class MessageService {

    public void send(String phone, String message) {
        System.out.println("Sending to " + phone + " : " + message);
    }
}
