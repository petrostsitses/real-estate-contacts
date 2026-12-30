package com.petrostsitses;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ContactService {
    private final ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository){

        this.contactRepository = contactRepository;
    }

    public Contact addContact(String phoneNumber,DoNotCallReason reason){
        if(isInDoNotCallList(phoneNumber)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone Number already exists");
        }
        Contact contact = new Contact(phoneNumber,reason);
        return contactRepository.save(contact);
    }

    public boolean isInDoNotCallList(String phoneNumber){
        return contactRepository.findByPhoneNumber(phoneNumber).isPresent();
    }

    public void deleteContact(Long id){

        contactRepository.deleteById(id);
    }

    public Contact updateContact(Long id,String phoneNumber){
        if(isInDoNotCallList(phoneNumber)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone Number already exists");
        }
        Contact contact = contactRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Contact not found"));
        contact.setPhoneNumber(phoneNumber);
        return contactRepository.save(contact);

    }
}
