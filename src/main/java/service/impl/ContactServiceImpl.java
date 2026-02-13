package service.impl;

import entity.Contact;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import repository.ContactRepository;
import service.ContactService;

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
    public void removeContact(Long userId, Long contactUserId) {
        repository.deleteByUserIdAndContactUserId(userId, contactUserId);
    }
}
