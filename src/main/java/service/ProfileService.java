package service;

import dto.CreateProfileRequest;
import dto.UpdateProfileRequest;
import entity.UserProfile;

public interface ProfileService {

    UserProfile createProfile(CreateProfileRequest request);

    UserProfile getProfile(Long userId);

    UserProfile updateProfile(Long userId, UpdateProfileRequest request);

    void deleteProfile(Long userId);

    void updateLastSeen(Long userId);

    void updateStatus(Long userId, String status);
}
