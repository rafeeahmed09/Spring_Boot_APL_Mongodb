package com.edigest.spring.Repository;

import com.edigest.spring.Entity.Signup_Entity;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface Service_call_Repository_Signup extends MongoRepository<Signup_Entity, ObjectId> {


}
