package com.SSCoders.journalApplication.repository;

import com.SSCoders.journalApplication.entity.Users;
import org.bson.types.ObjectId;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<Users , ObjectId> {
    Users findByUserName(String userName);
}
