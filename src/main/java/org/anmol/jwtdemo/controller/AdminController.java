package org.anmol.jwtdemo.controller;

import org.anmol.jwtdemo.entity.MyUser;
import org.anmol.jwtdemo.service.MyUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private MyUserService myUserService;

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/viewAll-Data")
    public List<MyUser> viewAll(){
        System.out.println("kjhgfdsa");

//        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
//        System.out.println(authentication.getAuthorities());
        return myUserService.getAll();
    }
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/delete-data/{id}")
    public String deleteData(@PathVariable Integer id){
        myUserService.deleteDetails(id);
        return "Data deleted successfully";
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/update-data/{id}")
    public MyUser updateData(@PathVariable Integer id,@RequestBody MyUser myUser){
        return myUserService.updateUser(id,myUser);
    }
}
