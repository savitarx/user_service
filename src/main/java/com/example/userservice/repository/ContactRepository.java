package com.example.userservice.repository;

import com.example.userservice.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ContactRepository extends JpaRepository<Contact, Long> {

    List<Contact> findByUserId(Long userId);

    Optional<Contact> findByUserIdAndContactUserId(Long userId, Long contactUserId);

    void deleteByUserIdAndContactUserId(Long userId, Long contactUserId);
}
