package com.wushu.wushu.entity.common;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Table(schema = "common", name = "verification_token")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VerificationToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_user", nullable = false, updatable = false)
    private User user;

    @Size(max = 10)
    @Column(nullable = false, updatable = false, length = 10)
    private String token;

    @Column(name = "expiry_date", nullable = false, insertable = false, updatable = false)
    private OffsetDateTime expiryDate;

    private boolean used = false;

    @Column(name = "created_at", nullable = false, insertable = false, updatable = false)
    private OffsetDateTime createdAt;

    public VerificationToken(User user, String token) {
//        User user = new User();
//        user.setId(userId);
        this.user = user;
        this.token = token;
    }
}