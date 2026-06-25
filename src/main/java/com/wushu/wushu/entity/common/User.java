package com.wushu.wushu.entity.common;


import com.wushu.wushu.entity.enums.Role;
import com.wushu.wushu.entity.enums.RoleConverter;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Table(schema = "common", name = "user")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 100)
    private String surname;

    @Column(unique = true, nullable = false, length = 255)
    private String email;

    @Column(nullable = false, length = 255)
    private String password;

    private int age;

    @Convert(converter = RoleConverter.class)
    @Column(nullable = false)
    private Role role;

    @Column(length = 20)
    private String phone;

    private boolean active = true;

    @Column(nullable = false, updatable = false, insertable = false)
    private OffsetDateTime createdAt;

    @Column(nullable = false, updatable = false, insertable = false)
    private OffsetDateTime updatedAt;

    @Column(name = "email_verified")
    private boolean emailVerified = false;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User user)) return false;
        return id != null && id.equals(user.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}