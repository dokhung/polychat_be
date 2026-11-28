package com.example.polychat_be.auth.refreshtoken.entity;

import com.example.polychat_be.auth.common.entity.UserEntity;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity(name = "RefreshToken")
@Table(name = "refresh_token")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "tokenHash")
public class RefreshTokenEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private UserEntity user;
    @Column(nullable = false, unique = true, length = 128)
    private String tokenHash;
    @Column(nullable = false)
    private Instant expiresAt;
    @Column(nullable = false)
    private boolean revoked;
}
