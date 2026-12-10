package com.api.utils;

import com.api.config.ConfigManager;

public class AuthManager {
    private static String accessToken;

    public static synchronized String getToken() {
        if (accessToken == null) {
            // In real projects, call your /auth/login endpoint here to fetch a fresh token
            accessToken = ConfigManager.get("auth.token");
        }
        return accessToken;
    }
}