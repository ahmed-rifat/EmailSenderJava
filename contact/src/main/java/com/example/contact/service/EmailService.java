package com.example.contact.service;

import com.example.contact.model.ContactRequest;

public interface EmailService {
    void sendContactEmail(ContactRequest request);

}
