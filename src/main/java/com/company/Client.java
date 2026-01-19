package com.company;

import java.util.regex.Pattern;

public class Client {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private Integer age;
    private GenderClient gender;
    private Boolean isVip;

    public Client() {}
    public Client(Long id,String firstName, String lastName, String email, String phoneNumber, Integer age, Boolean isVip,GenderClient gender) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.age = age;
        this.isVip = isVip;
        this.gender = gender;
    }

    public void changeVip(){
        this.isVip = !isVip;
    }
    public void changePhoneNumber(String phoneNumber){
        if (Pattern.matches("\\+373([0-9]{8})",phoneNumber)){
            this.phoneNumber = phoneNumber;
        }else{
            throw new IllegalArgumentException("Invalid phone number");
        }
    }
    public void changeEmail(String email){
        if (Pattern.matches("\\b[\\w\\.-]+@[\\w\\.-]+\\.\\w{2,4}\\b",email)){
            this.email = email;
        }else{
            throw new IllegalArgumentException("Invalid email");
        }
    }

//    GET
    public Long getId() {
        return id;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public String getEmail() {
        return email;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public Integer getAge() {
        return age;
    }
    public Boolean isVip() {
        return isVip;
    }
    public GenderClient getGender() {
        return gender;
    }
}
