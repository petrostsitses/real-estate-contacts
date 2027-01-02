package com.petrostsitses;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ContactService {
    private final ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository){

        this.contactRepository = contactRepository;
    }

    public Contact addContact(String phoneNumber,DoNotCallReason reason, ContactSource source, String notes){
        String cleanedPhoneNumber = cleanPhoneNumber(phoneNumber);
        if(!isTenDigitPhoneNumber(cleanedPhoneNumber)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Phone Number must have 10 digits");
        }
        if(isInDoNotCallList(cleanedPhoneNumber)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone Number already exists");
        }

        Contact contact = new Contact(cleanedPhoneNumber,reason,source, notes);
        return contactRepository.save(contact);
    }

    public boolean isInDoNotCallList(String phoneNumber){
        String cleanedPhoneNumber = cleanPhoneNumber(phoneNumber);
        if(!isTenDigitPhoneNumber(cleanedPhoneNumber)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Phone Number must have 10 digits");
        }
        return contactRepository.findByPhoneNumber(cleanedPhoneNumber).isPresent();
    }

    public void deleteContact(Long id){

        contactRepository.deleteById(id);
    }

    public Contact updateContact(Long id,String phoneNumber, DoNotCallReason reason, ContactSource source,String notes){
        String cleanedPhoneNumber =  cleanPhoneNumber(phoneNumber);
        Contact contact = contactRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Contact not found"));

        if(!isTenDigitPhoneNumber(cleanedPhoneNumber)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Phone Number must have 10 digits");
        }
        if(!contact.getPhoneNumber().equals(cleanedPhoneNumber) && isInDoNotCallList(cleanedPhoneNumber)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone Number already exists");
        }

        contact.setPhoneNumber(cleanedPhoneNumber);
        contact.setReason(reason);
        contact.setSource(source);
        contact.setNotes(notes);
        return contactRepository.save(contact);

    }

    public List<Contact> getAllContacts(){

        return contactRepository.findAll();
    }

    private String cleanPhoneNumber(String phoneNumber){
        return phoneNumber.replace(" ", "");
    }

    private boolean isTenDigitPhoneNumber(String phoneNumber){
        return phoneNumber.matches("[0-9]{10}");

    }
}
