package com.hawana.springmvcproject;

import jakarta.persistence.*;

//Create Entity Model layer
@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;

    @Version
    private Integer version;

    public Student(){}
    public Student(Long id, String name, String email){
        this.id = id;
        this.name = name;
        this.email = email;

    }
    //getter & setters

    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email= email;
    }
}
