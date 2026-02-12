package entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="user_profile")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UserProfile {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false,unique=true)
    private long userId;

    @Column(nullable=false)
    private String name;

    @Column(nullable=false)
    private String bio;

    @Column(nullable=false)
    private String profilePicUrl;

    @Column(nullable=false)
    private LocalDateTime lastSeen;

    @Column(nullable=false)
    private String status;
}
