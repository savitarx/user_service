package com.example.userservice.service.impl;

import com.example.userservice.dto.CreateProfileRequest;
import com.example.userservice.dto.UpdateProfileRequest;
import com.example.userservice.entity.UserProfile;
import com.example.userservice.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.userservice.repository.UserProfileRepository;
import com.example.userservice.service.ProfileService;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProfileServiceImpl implements ProfileService {

    private final UserProfileRepository repository;

    @Override
    public UserProfile createProfile(CreateProfileRequest request) {

        if (repository.existsByUserId(request.getUserId()))
            throw new RuntimeException("Profile already exists");

        UserProfile profile = new UserProfile();
        profile.setUserId(request.getUserId());
        profile.setDisplayName(request.getDisplayName());
        profile.setBio(request.getBio());
        profile.setLastSeen(LocalDateTime.now());
        profile.setStatus("Hey there! I am using ChatApp");

        return repository.save(profile);
    }

    @Override
    public UserProfile getProfile(Long userId) {
        return repository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found"));
    }

    @Override
    public UserProfile updateProfile(Long userId, UpdateProfileRequest request) {

        UserProfile profile = getProfile(userId);

        if(request.getDisplayName()!=null)
            profile.setDisplayName(request.getDisplayName());

        if(request.getBio()!=null)
            profile.setBio(request.getBio());

        if(request.getProfilePicUrl()!=null)
            profile.setProfilePicUrl(request.getProfilePicUrl());

        if(request.getStatus()!=null)
            profile.setStatus(request.getStatus());

        return repository.save(profile);
    }

    @Override
    public void deleteProfile(Long userId) {
        UserProfile profile = getProfile(userId);
        repository.delete(profile);
    }

    @Override
    public void updateLastSeen(Long userId) {
        UserProfile profile = getProfile(userId);
        profile.setLastSeen(LocalDateTime.now());
        repository.save(profile);
    }

    @Override
    public void updateStatus(Long userId, String status) {
        UserProfile profile = getProfile(userId);
        profile.setStatus(status);
        repository.save(profile);
    }
}
