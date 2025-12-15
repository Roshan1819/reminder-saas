package com.saas.reminder_saas.service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.springframework.stereotype.Service;

@Service
public class WhatsAppLinkService {

    /**
     * Generates WhatsApp click-to-chat link
     *
     * @param phone   Patient phone with country code (e.g. 919876543210)
     * @param message Prefilled WhatsApp message
     * @return WhatsApp click-to-chat URL
     */
    public String generateLink(String phone, String message) {

        String encodedMessage =
                URLEncoder.encode(message, StandardCharsets.UTF_8);

        return "https://wa.me/" + phone + "?text=" + encodedMessage;
    }
}
