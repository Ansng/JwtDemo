package org.anmol.jwtdemo.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.anmol.jwtdemo.dto.RefreshRequest;
import org.anmol.jwtdemo.entity.BlacklistedToken;
import org.anmol.jwtdemo.entity.MyUser;
import org.anmol.jwtdemo.repository.BlacklistedTokenRepository;
import org.anmol.jwtdemo.repository.RefreshTokenRepository;
import org.anmol.jwtdemo.service.MyUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private MyUserService myUserService;
    @Autowired
    private RefreshTokenRepository refreshTokenRepository;
    @Autowired
    private BlacklistedTokenRepository blacklistedTokenRepository;

    @PostMapping("/save-user")
    public String createMyUser(@RequestBody MyUser myUser){
        myUserService.saveData(myUser);
        return "Data saved successfully";
    }
    @GetMapping("/view-data/{id}")
    public Optional<MyUser> viewData(@PathVariable Integer id){
        return myUserService.getData(id);
    }
    @PostMapping("/logout")
    public String logout(@RequestBody RefreshRequest refreshRequest, HttpServletRequest request){

         refreshTokenRepository.deleteByRefreshToken(refreshRequest.getRefreshToken());
         String authHeader=request.getHeader("Authorization");
         String token=authHeader.substring(7);
        BlacklistedToken blacklistedToken=new BlacklistedToken();
        blacklistedToken.setToken(token);
        blacklistedTokenRepository.save(blacklistedToken);

         return "logout successfully";
    }
}
