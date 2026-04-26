package com.edigest.spring.Repository;

import com.edigest.spring.Entity.Login_Entity;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface Service_call_Repository_Login extends MongoRepository<Login_Entity, ObjectId> {
    Login_Entity findByUsername(String username);
}
