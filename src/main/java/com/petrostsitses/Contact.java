package com.petrostsitses;

import jakarta.persistence.*;

@Entity

public class Contact {
    @Column(nullable = false, unique = true)
    private String phoneNumber;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Contact(){}

    public Contact(String phoneNumber ){
        this.phoneNumber = phoneNumber;

    }

    public String getPhoneNumber() {

        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber){
        this.phoneNumber = phoneNumber;
    }


    public Long getId(){
        return id;
    }
}
