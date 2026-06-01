package org.anmol.jwtdemo.controller;

import org.anmol.jwtdemo.dto.LoginRequest;
import org.anmol.jwtdemo.dto.RefreshRequest;
import org.anmol.jwtdemo.dto.TokenResponse;
import org.anmol.jwtdemo.entity.MyUser;
import org.anmol.jwtdemo.entity.RefreshToken;
import org.anmol.jwtdemo.jwt.JwtUtil;
import org.anmol.jwtdemo.repository.MyUserRepository;
import org.anmol.jwtdemo.repository.RefreshTokenRepository;
import org.anmol.jwtdemo.service.MyUserService;
import org.anmol.jwtdemo.service.RefreshTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
public class AuthController {
    @Autowired
    private MyUserRepository myUserRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private MyUserService myUserService;
    @Autowired
    private RefreshTokenService refreshTokenService;

    @PostMapping("/login")
    public Map<String,String> login(@RequestBody LoginRequest loginRequest){
        MyUser user=myUserRepository.findByEmail(loginRequest.getEmail()).orElseThrow(()->new RuntimeException("user not found"));
        if (passwordEncoder.matches(loginRequest.getPassword(),user.getPassword())){
            String accessToken= jwtUtil.generateToken(user.getEmail(), user.getRole());
            String refreshToken=jwtUtil.generateRefreshToken(user.getEmail(),user.getRole());
            myUserService.saveRefreshToken(user.getEmail(),refreshToken);
            Map<String,String> token=new HashMap<>();
            token.put("accessToken",accessToken);
            token.put("refreshToken",refreshToken);
            return token;
        }
        throw new RuntimeException("Invalid Credentials");
    }

    @PostMapping("/refresh")
    public TokenResponse refreshToken(@RequestBody RefreshRequest request){

        return refreshTokenService.refreshToken(request);

    }
}
