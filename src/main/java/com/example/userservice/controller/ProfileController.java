package com.example.userservice.controller;

import com.example.userservice.dto.CreateProfileRequest;
import com.example.userservice.dto.UpdateProfileRequest;
import com.example.userservice.entity.UserProfile;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.example.userservice.service.ProfileService;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService service;

    @PostMapping
    public UserProfile create(@RequestBody CreateProfileRequest request){
        return service.createProfile(request);
    }

    @GetMapping("/{userId}")
    public UserProfile get(@PathVariable Long userId){
        return service.getProfile(userId);
    }

    @PutMapping("/{userId}")
    public UserProfile update(@PathVariable Long userId,
                              @RequestBody UpdateProfileRequest request){
        return service.updateProfile(userId, request);
    }

    @DeleteMapping("/{userId}")
    public void delete(@PathVariable Long userId){
        service.deleteProfile(userId);
    }

    @PatchMapping("/{userId}/last-seen")
    public void updateLastSeen(@PathVariable Long userId){
        service.updateLastSeen(userId);
    }

    @PatchMapping("/{userId}/status")
    public void status(@PathVariable Long userId,
                       @RequestParam String status){
        service.updateStatus(userId, status);
    }
}
