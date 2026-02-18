package com.example.userservice.service;

import com.example.userservice.entity.Contact;
import java.util.List;

public interface ContactService {

    Contact addContact(Long userId, Long contactUserId);

    List<Contact> getContacts(Long userId);

    void removeContact(Long userId, Long contactUserId);
}
