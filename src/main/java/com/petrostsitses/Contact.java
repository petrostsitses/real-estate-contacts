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
    @Enumerated(EnumType.STRING)
    private ContactSource source;
    @Column(length = 1000)
    private String notes;

    public Contact(){}

    public Contact(String phoneNumber, DoNotCallReason reason,ContactSource source,String notes){
        this.phoneNumber = phoneNumber;
        this.reason = reason;
        this.source = source;
        this.notes = notes;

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

    public String getReasonLabel(){
        if(reason == null){
            return null;
        }
        return reason.getLabel();
    }

    public void setReason(DoNotCallReason reason) {

        this.reason = reason;
    }

    public ContactSource getSource() {
        return source;
    }

    public String getSourceLabel(){
        if(source == null){
            return null;
        }
        return source.getLabel();
    }

    public void setSource(ContactSource source) {
        this.source = source;
    }

    public String getNotes(){
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}

