package com.hirenest.ai.service;

import com.hirenest.ai.model.RefreshToken;
import com.hirenest.ai.model.User;

public interface RefreshTokenService {

    public String createRefreshToken(User user);
    public RefreshToken validateRefreshToken(String token);
    public void revokeToken(RefreshToken refreshToken);

}
