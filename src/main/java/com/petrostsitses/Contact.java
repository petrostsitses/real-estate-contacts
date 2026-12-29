package com.petrostsitses;

import jakarta.persistence.*;

@Entity

public class Contact {
    @Column(nullable = false, unique = true)
    private String phoneNumber;
    private boolean canCall;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Contact(){}

    public Contact(String phoneNumber, boolean canCall){
        this.phoneNumber = phoneNumber;
        this.canCall = canCall;
    }

    public String getPhoneNumber() {

        return phoneNumber;
    }

    public boolean isCanCall() {

        return canCall;
    }


    public Long getId(){
        return id;
    }
}
