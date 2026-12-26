package com.psb.meeting_scheduler.auth;

public interface AuthenticationProvider {

    UserInfo authenticate(
            String username,
            String password);
}
