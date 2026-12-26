package com.psb.meeting_scheduler.auth;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class MockLdapAuthenticationProvider
        implements AuthenticationProvider {

    private final Map<String,String> users =
            new HashMap<>();

    @PostConstruct
    public void init() {

        users.put("I03155", "admin123");
        users.put("imran", "welcome123");
        users.put("admin1", "welcome123");
    }

    @Override
    public UserInfo authenticate(
            String username,
            String password) {

        String storedPassword =
                users.get(username);

        if(storedPassword == null) {

            throw new RuntimeException(
                    "Invalid username");
        }

        if(!storedPassword.equals(password)) {

            throw new RuntimeException(
                    "Invalid password");
        }

        return UserInfo.builder()
                .username(username)
                .displayName(username)
                .email(username +
                        "@psb.bank.in")
                .admin("I03155"
                        .equals(username) || "admin1"
                        .equals(username))
                .build();
    }
}