package com.doctorfinder.notification.service;

import java.util.Map;

public interface EmailService {

    /** Send a plain-text email */
    void sendSimple(String to, String subject, String body);

    /** Send an HTML email built from a Thymeleaf template */
    void sendHtml(String to, String subject, String templateName, Map<String, Object> variables);
}
