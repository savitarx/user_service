package com.example.userservice.controller;

import com.example.userservice.entity.Contact;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.example.userservice.service.ContactService;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
@RequiredArgsConstructor
public class ContactController {

    private final ContactService service;

    @PostMapping
    public Contact add(@RequestParam Long userId,
                       @RequestParam Long contactUserId){
        return service.addContact(userId, contactUserId);
    }

    @GetMapping("/{userId}")
    public List<Contact> get(@PathVariable Long userId){
        return service.getContacts(userId);
    }

    @DeleteMapping
    public void remove(@RequestParam Long userId,
                       @RequestParam Long contactUserId){
        service.removeContact(userId, contactUserId);
    }
}
