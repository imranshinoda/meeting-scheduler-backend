package com.psb.meeting_scheduler.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_role")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRole {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ldap_user_id", nullable = false)
    private String ldapUserId;

    @Column(name = "role_name", nullable = false)
    private String roleName;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
