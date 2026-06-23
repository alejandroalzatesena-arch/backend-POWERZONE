package com.powerzone.security;

public class JwtConstants {

    private JwtConstants() {
    }

    public static final String SECRET_KEY = "PowerZoneSecretKeyPowerZoneSecretKey2026";

    public static final long EXPIRATION_TIME = 86400000;

    public static final String TOKEN_PREFIX = "Bearer ";

    public static final String HEADER_STRING = "Authorization";

}