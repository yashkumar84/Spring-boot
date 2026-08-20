package com.brainmentors.taskapp.security;

import org.springframework.stereotype.Component;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class TokenStore {

    // token -> username, kept in memory while the app runs
    private final Map<String, String> tokens = new ConcurrentHashMap<>();

    public String issueToken(String username) {
        String token = UUID.randomUUID().toString();
        tokens.put(token, username);
        return token;
    }

    public String getUsername(String token) {
        return tokens.get(token);
    }

    public void invalidate(String token) {
        tokens.remove(token);
    }
}
