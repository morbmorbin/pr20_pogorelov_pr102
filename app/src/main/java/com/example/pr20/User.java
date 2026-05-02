package com.example.pr20;

public class User {
    public String name, surname, mail, phone, age, city;

    public User() {
        // firebase
    }

    public User(String name, String surname, String mail,
                String phone, String age, String city) {
        this.name = name;
        this.surname = surname;
        this.mail = mail;
        this.phone = phone;
        this.age = age;
        this.city = city;

    }
}
