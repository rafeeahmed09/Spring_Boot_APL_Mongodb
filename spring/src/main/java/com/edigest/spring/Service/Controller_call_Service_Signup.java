package com.edigest.spring.Service;

import com.edigest.spring.Entity.Signup_Entity;
import com.edigest.spring.Repository.Service_call_Repository_Signup;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


import java.util.List;
import java.util.Optional;
@Component
public class Controller_call_Service_Signup {


    @Autowired
    private Service_call_Repository_Signup Signup;


    public void saveEntry(Signup_Entity signup){
        Signup.save(signup);

    }

    public List<Signup_Entity> getAll(){
        return Signup.findAll();
    }

    public Optional<Signup_Entity>FindById(ObjectId id){
        return Signup.findById(id);
    }

    public void deleteById(ObjectId Id){
        Signup.deleteById(Id);
    }
}
