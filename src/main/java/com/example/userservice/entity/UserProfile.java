package com.example.userservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="user_profiles")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UserProfile {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false,unique=true)
    private Long userId;

    @Column(nullable=false)
    private String displayName;

    @Column(nullable=false,length = 250)
    private String bio;

    private String profilePicUrl;
    private LocalDateTime lastSeen;
    private String status;
}
