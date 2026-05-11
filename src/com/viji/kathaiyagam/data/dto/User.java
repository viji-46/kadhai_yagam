package com.viji.kathaiyagam.data.dto;

import java.time.LocalDate;

public class User {

    // fields
    private int userId;
    private String userName;
    private String password;
    private String email;
    private Role role;
    private LocalDate date;
    private String address;
    private String phoneNum;
    // role enum
     public enum Role
    {
        ADMIN,CUSTOMER;
    }

    // constructor

    public User(){}

    // getters
    public int getUserId()
    {
        return userId;
    }
    public String getUserName()
    {
        return userName;
    }
    public String getPassword()
    {
        return password;
    }
    public String getEmail()
    {
        return email;
    }
    public Role getRole()
    {
        return role;
    }
    public LocalDate getDate()
    {
        return date;
    }
    public String getAddress()
    {
        return address;
    }
    public String getPhoneNum()
    {
        return phoneNum;
    }
    // setters

    public void setUserId(int userId)
    {
        this.userId = userId;
    }
    public void setUserName(String userName)
    {
        this.userName = userName;
    }
    public void setPassword(String password)
    {
        this.password = password;
    }
    public void setEmail(String email)
    {
        this.email = email;
    }
    public void setRole(Role role)
    {
        this.role = role;
    }
    public void setDate(LocalDate date)
    {
        this.date = date;
    }
    public void setAddress(String address)
    {
        this.address = address;
    }
    public void setPhoneNum(String phoneNum)
    {
        this.phoneNum = phoneNum;
    }

    // tostring
    @Override
    public String toString() {
        return "User{" +
                "userId="       + userId           +
                ", username='"  + userName  + '\'' +
                ", email='"     + email     + '\'' +
                ", role="       + role             +
                ", date="       + date             +
                ", address"     + address   +'\''  +
                ", phonenumber" + phoneNum  +'\''  +
                '}';
    }
}
