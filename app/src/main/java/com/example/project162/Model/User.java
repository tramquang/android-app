package com.example.project162.Model;

import java.io.Serializable;

public class User implements Serializable {
    private int Id;
    private String UserName;
    private String PassWord;

    public User(int id, String userName, String passWord) {
        Id = id;
        UserName = userName;
        PassWord = passWord;
    }

    public User(String userName, String passWord) {
        UserName = userName;
        PassWord = passWord;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getUserName() {
        return UserName;
    }

    public void setUserName(String userName) {
        UserName = userName;
    }

    public String getPassWord() {
        return PassWord;
    }

    public void setPassWord(String passWord) {
        PassWord = passWord;
    }
}
