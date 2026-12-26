package com.psb.meeting_scheduler.auth;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthProviderFactory {

    @Value("${app.auth.provider}")
    private String provider;

    private final MockLdapAuthenticationProvider
            mockProvider;

    private final RealLdapAuthenticationProvider
            ldapProvider;

    public AuthenticationProvider getProvider() {

        if("ldap".equalsIgnoreCase(
                provider)) {

            return ldapProvider;
        }

        return mockProvider;
    }
}