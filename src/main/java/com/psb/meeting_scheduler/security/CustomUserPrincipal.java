package com.psb.meeting_scheduler.security;

import lombok.*;

@Getter
@Builder
@AllArgsConstructor
public class CustomUserPrincipal {

    private String username;

    private String email;

    private String role;
}
