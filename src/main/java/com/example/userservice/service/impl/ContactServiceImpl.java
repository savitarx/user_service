package com.example.userservice.service.impl;

import com.example.userservice.entity.Contact;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.userservice.repository.ContactRepository;
import com.example.userservice.service.ContactService;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContactServiceImpl implements ContactService {

    private final ContactRepository repository;

    @Override
    public Contact addContact(Long userId, Long contactUserId) {

        repository.findByUserIdAndContactUserId(userId, contactUserId)
                .ifPresent(c -> { throw new RuntimeException("Contact already exists"); });

        Contact contact = new Contact();
        contact.setUserId(userId);
        contact.setContactUserId(contactUserId);
        contact.setAddedAt(LocalDateTime.now());

        return repository.save(contact);
    }

    @Override
    public List<Contact> getContacts(Long userId) {
        return repository.findByUserId(userId);
    }

    @Override
    @Transactional
    public void removeContact(Long userId, Long contactUserId) {
        repository.deleteByUserIdAndContactUserId(userId, contactUserId);
    }
}
