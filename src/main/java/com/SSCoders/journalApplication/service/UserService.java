package com.SSCoders.journalApplication.service;

import com.SSCoders.journalApplication.entity.JournalEntry;
import com.SSCoders.journalApplication.entity.Users;
import com.SSCoders.journalApplication.repository.JournalEntryRepository;
import com.SSCoders.journalApplication.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class UserService {

    @Autowired
    private UserRepository userRepository;


    public void saveEntry(Users users){
        userRepository.save(users);
    }

    public List<Users> getAll(){
     return userRepository.findAll();
    }


    public Optional<Users> findById(ObjectId id){
        return userRepository.findById(id);
    }

    public void deleteById(ObjectId id){
        userRepository.deleteById(id);
    }

    public  Users findByUserName(String userName){
        return userRepository.findByUserName(userName);
    }
}
