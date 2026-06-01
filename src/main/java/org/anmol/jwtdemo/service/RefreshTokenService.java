package org.anmol.jwtdemo.service;

import org.anmol.jwtdemo.dto.RefreshRequest;
import org.anmol.jwtdemo.dto.TokenResponse;
import org.anmol.jwtdemo.entity.RefreshToken;
import org.anmol.jwtdemo.jwt.JwtUtil;
import org.anmol.jwtdemo.repository.RefreshTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class RefreshTokenService {

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;
    @Autowired
    private JwtUtil jwtUtil;

    @Transactional
    public TokenResponse refreshToken(RefreshRequest request) {

        String oldRefreshToken = request.getRefreshToken();
        Optional<RefreshToken> tokenFromDb = refreshTokenRepository.findByRefreshToken(oldRefreshToken);
        if (tokenFromDb.isEmpty()) {
            throw new RuntimeException("Refresh Token not found");
        }
        if (jwtUtil.validateToken(oldRefreshToken)) {

            String username = jwtUtil.extractUsername(oldRefreshToken);
            String role = jwtUtil.extractClaims(oldRefreshToken).get("role", String.class);
            refreshTokenRepository.deleteByRefreshToken(oldRefreshToken);
            String newAccessToken = jwtUtil.generateToken(username, role);
            String newRefreshToken = jwtUtil.generateRefreshToken(username, role);
            RefreshToken refreshToken = new RefreshToken();
            refreshToken.setEmail(username);
            refreshToken.setRefreshToken(newRefreshToken);
            refreshTokenRepository.save(refreshToken);
            return new TokenResponse(newAccessToken,newRefreshToken);
        }
        throw new RuntimeException("Invalid Refresh Token");
    }
}
