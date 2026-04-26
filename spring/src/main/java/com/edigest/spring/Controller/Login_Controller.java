package com.edigest.spring.Controller;

import com.edigest.spring.Entity.Login_Entity;
import com.edigest.spring.Service.Controller_call_Service_Login;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping({"/User", "/user"})
public class Login_Controller {

    @Autowired
    private Controller_call_Service_Login Login;

    @GetMapping
    public ResponseEntity<List<Login_Entity>> getall(){
        List<Login_Entity> all = Login.getAll();
        return new ResponseEntity<>(all, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Login_Entity> create(@RequestBody Login_Entity login){
        Login.saveEntry(login);
        return new ResponseEntity<>(login, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<?> update(@RequestBody Login_Entity login){
          Login_Entity existing = Login.findByUsername(login.getUsername());
          if(existing == null){
              return new ResponseEntity<>(HttpStatus.NOT_FOUND);
          }

          existing.setPassword(login.getPassword());
          Login.saveEntry(existing);
          return new ResponseEntity<>(existing, HttpStatus.OK);

    }



}
