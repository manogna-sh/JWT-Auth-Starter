package org.example.DTO;

public record TokenPair(
        String accessToken,
        String refreshToken
) {}

