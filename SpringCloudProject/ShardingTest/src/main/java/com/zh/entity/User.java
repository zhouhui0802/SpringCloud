package com.zh.entity;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class User {

    int id;
    String name;
    String passwd;

    public User(String name,String passwd){
        this.name=name;
        this.passwd=passwd;
    }
}
