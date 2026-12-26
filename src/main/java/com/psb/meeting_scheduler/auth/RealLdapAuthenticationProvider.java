package com.psb.meeting_scheduler.auth;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
public class RealLdapAuthenticationProvider
        implements AuthenticationProvider {

    @Override
    public UserInfo authenticate(
            String username,
            String password) {

        throw new UnsupportedOperationException(
                "LDAP not configured");
    }
}