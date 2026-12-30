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

    public Contact addContact(String phoneNumber,DoNotCallReason reason, ContactSource source){
        if(isInDoNotCallList(phoneNumber)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone Number already exists");
        }
        Contact contact = new Contact(phoneNumber,reason,source);
        return contactRepository.save(contact);
    }

    public boolean isInDoNotCallList(String phoneNumber){
        return contactRepository.findByPhoneNumber(phoneNumber).isPresent();
    }

    public void deleteContact(Long id){

        contactRepository.deleteById(id);
    }

    public Contact updateContact(Long id,String phoneNumber, DoNotCallReason reason, ContactSource source){
        Contact contact = contactRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Contact not found"));
        if(!contact.getPhoneNumber().equals(phoneNumber) && isInDoNotCallList(phoneNumber)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone Number already exists");
        }

        contact.setPhoneNumber(phoneNumber);
        contact.setReason(reason);
        contact.setSource(source);
        return contactRepository.save(contact);

    }
}
