package com.petrostsitses;

import org.springframework.stereotype.Service;

@Service
public class ContactService {
    private final ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository){

        this.contactRepository = contactRepository;
    }

    public Contact addContact(String phoneNumber){
        Contact contact = new Contact(phoneNumber);
        return contactRepository.save(contact);
    }

    public boolean isInDoNotCallList(String phoneNumber){
        return contactRepository.findByPhoneNumber(phoneNumber).isPresent();
    }

    public void deleteContact(Long id){

        contactRepository.deleteById(id);
    }

    public Contact updateContact(Long id,String phoneNumber){
        Contact contact = contactRepository.findById(id).orElseThrow();
        contact.setPhoneNumber(phoneNumber);
        return contactRepository.save(contact);

    }
}
