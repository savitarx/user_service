package com.example.userservice.dto;

import lombok.Data;

@Data
public class CreateProfileRequest {
    private Long userId;
    private String displayName;
    private String bio;
}
