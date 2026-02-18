package com.example.userservice.service;

import com.example.userservice.dto.CreateProfileRequest;
import com.example.userservice.dto.UpdateProfileRequest;
import com.example.userservice.entity.UserProfile;

public interface ProfileService {

    UserProfile createProfile(CreateProfileRequest request);

    UserProfile getProfile(Long userId);

    UserProfile updateProfile(Long userId, UpdateProfileRequest request);

    void deleteProfile(Long userId);

    void updateLastSeen(Long userId);

    void updateStatus(Long userId, String status);
}
