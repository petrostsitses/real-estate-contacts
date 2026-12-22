package com.petrostsitses;

public class Contact {
    private String phoneNumber;
    private boolean canCall;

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
}
