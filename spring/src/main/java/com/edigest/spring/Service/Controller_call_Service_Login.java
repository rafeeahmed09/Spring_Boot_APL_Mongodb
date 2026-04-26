package com.edigest.spring.Service;

import com.edigest.spring.Entity.Login_Entity;
import com.edigest.spring.Repository.Service_call_Repository_Login;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class Controller_call_Service_Login {

    @Autowired
    private Service_call_Repository_Login Login;



    // 1.Post
    public void saveEntry(Login_Entity login){
        Login.save(login);
    }

    // 2 Get

    public List<Login_Entity> getAll(){
        return Login.findAll();
    }

    public Optional<Login_Entity> getOne(ObjectId id){
        return Login.findById(id);
    }

    // 3 Delete
    public void delete(ObjectId id){
        Login.deleteById(id) ;
    }

    public Login_Entity findByUsername(String username){
        return Login.findByUsername(username);

    }
}
