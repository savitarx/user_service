package com.example.userservice.dto;

import lombok.Data;

@Data
public class UpdateProfileRequest {
    private String displayName;
    private String bio;
    private String profilePicUrl;
    private String status;
}
