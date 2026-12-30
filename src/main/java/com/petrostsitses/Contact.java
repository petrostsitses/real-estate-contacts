package com.petrostsitses;

import jakarta.persistence.*;

@Entity

public class Contact {
    @Column(nullable = false, unique = true)
    private String phoneNumber;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private DoNotCallReason reason;

    public Contact(){}

    public Contact(String phoneNumber, DoNotCallReason reason){
        this.phoneNumber = phoneNumber;
        this.reason = reason;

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

    public DoNotCallReason getReason() {
        return reason;
    }

    public void setReason(DoNotCallReason reason) {
        this.reason = reason;
    }
}

