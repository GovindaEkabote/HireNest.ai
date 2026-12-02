package com.hirenest.ai.service.impl;

import com.hirenest.ai.exception.BadCredentialsException;
import com.hirenest.ai.model.RefreshToken;
import com.hirenest.ai.model.User;
import com.hirenest.ai.repository.RefreshTokenRepository;
import com.hirenest.ai.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;

@Service
@RequiredArgsConstructor
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private static final long REFRESH_TOKEN_EXPIRATION =
            7L * 24 * 60 * 60 * 1000;

    @Override
    public String createRefreshToken(User user) {
        byte[] randomBytes = new byte[32];
        new SecureRandom().nextBytes(randomBytes);

        String token = Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(randomBytes);

        RefreshToken token1 = RefreshToken.builder()
                .tokenHash(hashToken(token))
                .user(user)
                .expiryDate(
                        Instant.now().plusMillis(REFRESH_TOKEN_EXPIRATION)
                )
                .revoked(false)
                .build();
        refreshTokenRepository.save(token1);

        return token;
    }

    @Override
    public RefreshToken validateRefreshToken(String token) {
        String tokenHash = hashToken(token);

        RefreshToken refreshToken = refreshTokenRepository
                .findByTokenHash(tokenHash)
                .orElseThrow(() ->
                        new BadCredentialsException("Invalid refresh token"));

        if (refreshToken.isRevoked()) {
            throw new BadCredentialsException("Refresh token revoked");
        }

        if (refreshToken.getExpiryDate().isBefore(Instant.now())) {
            throw new BadCredentialsException("Refresh token expired");
        }

        return refreshToken;
    }

    @Override
    public void revokeToken(RefreshToken refreshToken) {
        refreshToken.setRevoked(true);
        refreshTokenRepository.save(refreshToken);
    }

    private String hashToken(String token){
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            byte[] hash = digest.digest(
                    token.getBytes(StandardCharsets.UTF_8)
            );

            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }
}
