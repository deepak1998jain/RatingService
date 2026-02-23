package org.example.model;


public class User {

    String name;

    String gender;

    String phoneNumber;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public int getPinCode() {
        return pinCode;
    }

    public void setPinCode(int pinCode) {
        this.pinCode = pinCode;
    }

    int pinCode;

    public User(String gender, String name, String phoneNumber, int pinCode) {
        this.gender = gender;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.pinCode = pinCode;
    }
}
