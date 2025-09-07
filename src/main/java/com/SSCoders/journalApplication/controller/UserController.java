package com.SSCoders.journalApplication.controller;

import com.SSCoders.journalApplication.entity.Users;
import com.SSCoders.journalApplication.repository.UserRepository;
import com.SSCoders.journalApplication.service.UserService;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public List<Users> getAll(){
        return userService.getAll();
    }

    @PostMapping
    public void createUser(@RequestBody Users users){
        userService.saveEntry(users);
    }

    @PutMapping("/{userName}")
    public ResponseEntity<?> updateUser(@RequestBody Users user, @PathVariable String userName){
       Users userInDb =  userService.findByUserName(userName);
       if (userInDb != null){
           userInDb.setUserName(user.getUserName());
           userInDb.setPassword(user.getPassword());
           userService.saveEntry(userInDb);
       }
       return new  ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
