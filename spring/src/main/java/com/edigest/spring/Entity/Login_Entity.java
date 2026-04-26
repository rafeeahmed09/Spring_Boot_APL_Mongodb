package com.edigest.spring.Entity;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "login_entries")
public class Login_Entity {

    @Id
    private ObjectId id;

    @Indexed(unique = true)
    private String username;

    private String password;

    @DBRef
    private List<Signup_Entity> signup = new ArrayList<>();

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Signup_Entity> getSignup() {
        return signup;
    }

    public void setSignup(List<Signup_Entity> signup) {
        this.signup = signup;
    }

}
