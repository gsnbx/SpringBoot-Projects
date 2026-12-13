package com.gsn.usermanagement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class User {

    private Long id;
    private String name;
    private String email;
    private String password;

    //getters
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long getId(){
        return id;   
    }
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public String getPassword(){
        return password;
    }

    //setters
    public void setId(Long id){
        this.id = id;
    }
    public void setName(String n){
        this.name = n;
    }
    public void setEmail(String mail){
        this.email = mail;
    }
    public void setPassword(String pwd){
        this.password = pwd;
    }

}
