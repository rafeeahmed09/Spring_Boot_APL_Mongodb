package com.edigest.spring.Controller;


import com.edigest.spring.Entity.Signup_Entity;
import com.edigest.spring.Service.Controller_call_Service_Signup;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Singup")
public class SignupController {

      @Autowired
    private Controller_call_Service_Signup Signup;

     @GetMapping
     public List<Signup_Entity> getall(){
         return Signup.getAll();
     }


     @PostMapping
     public boolean create(@RequestBody Signup_Entity signup){
          Signup.saveEntry(signup);
          return true;
     }

      @GetMapping("id/{myId}")
     public Signup_Entity getById(@PathVariable ObjectId myId){

         return Signup.FindById(myId).orElse(null);

     }


      @DeleteMapping("id/{myId}")
      public boolean deleteById(@PathVariable ObjectId myId){
         Signup.deleteById(myId);

         return true;
      }

    @PutMapping("/id/{myId}")
    public Signup_Entity update(
            @PathVariable ObjectId myId,
            @RequestBody Signup_Entity newEntry) {

        Signup_Entity oldEntry = Signup.FindById(myId).orElse(null);

        if (oldEntry != null) {
            oldEntry.setFirstName(newEntry.getFirstName());
            oldEntry.setLastName(newEntry.getLastName());
            oldEntry.setEmail(newEntry.getEmail());
            oldEntry.setPassword(newEntry.getPassword());

            Signup.saveEntry(oldEntry);
            return oldEntry;
        } else {
            return null;
        }

    }



}
