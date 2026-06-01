package org.anmol.jwtdemo.service;

import org.anmol.jwtdemo.entity.MyUser;
import org.anmol.jwtdemo.entity.RefreshToken;
import org.anmol.jwtdemo.exception.ResourceNotFoundException;
import org.anmol.jwtdemo.repository.MyUserRepository;
import org.anmol.jwtdemo.repository.RefreshTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Ref;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@Service
public class MyUserService {
    @Autowired
    private MyUserRepository myUserRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    @Transactional
    public void saveData(MyUser myUser){
        myUser.setPassword(passwordEncoder.encode(myUser.getPassword()));
        myUserRepository.save(myUser);
    }
    public Optional<MyUser> getData(Integer id){
        return myUserRepository.findById(id);
    }
    public List<MyUser> getAll(){
        List<MyUser> list=myUserRepository.findAll();
//        for (MyUser user1:user){
//            if (user1.getRole()==null||user1.getRole().isEmpty()) {
//                user1.setRole("USER");
//                myUserRepository.save(user1);
//            }
//            if (user1.getMobile()==null){
//                throw new RuntimeException("mobile number not available");
//            }
//       }
//        return user;

       return  list.stream()
                .map(this::customCheck)
               .toList();


    }
    public MyUser customCheck(MyUser user){

        {


            if (user == null) {
                throw new RuntimeException("User is null");
            }

            if (user.getName() == null || user.getName().isEmpty()) {
                user.setName("Default Name");
            }

            if (user.getMobile() == null) {
                user.setMobile(0);
            }
            if (user.getRole() == null || user.getRole().isEmpty()) {
                user.setRole("User");
            }
        }

        return user;
    }

    @Transactional
    public void deleteDetails(Integer id){
        myUserRepository.deleteById(id);
    }
    @Transactional
    public MyUser updateUser(Integer id,MyUser myUser){
        MyUser existingUser=myUserRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User with given id is not found on server"));
        if (myUser.getName()!=null) {
            existingUser.setName(myUser.getName());
        }
        if (myUser.getEmail()!=null) {
            existingUser.setEmail(myUser.getEmail());
        }
        if (myUser.getPassword()!=null) {
            existingUser.setPassword(myUser.getPassword());
        }
        return myUserRepository.save(existingUser);
    }
@Transactional
public RefreshToken saveRefreshToken(String email, String token){

     RefreshToken refreshToken = new RefreshToken();
     refreshToken.setEmail(email);
     refreshToken.setRefreshToken(token);

     return refreshTokenRepository.save(refreshToken);
    }

}
