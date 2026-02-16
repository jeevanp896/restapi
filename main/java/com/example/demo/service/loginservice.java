package com.example.demo.service;

import java.util.List;

import com.example.demo.models.login;

public interface loginservice {
public String add(login l);//adding single user
public List<login> getall();//getting multiple users
public String delete(String email);//deleting a user
public login getbyemail(String email);//getting single user
public String update(login l,String email);//updating 
public List<login> adddatas(List<login> l);//adding data
}
