package com.petrostsitses;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contacts")
public class ContactController {
    private final ContactService contactService;
    private final ContactImportService importService;

    public ContactController(ContactService contactService, ContactImportService importService){
        this.contactService = contactService;
        this.importService = importService;
    }

    @PostMapping
    public Contact addContact(@RequestBody Contact contact){
        return contactService.addContact(contact.getPhoneNumber(),contact.getReason(), contact.getSource(),contact.getNotes());
    }

    @PostMapping("/import")
    public void importContacts(@RequestBody String text){
        importService.importContacts(text);
    }

    @GetMapping("/check")
    public boolean checkNumber(@RequestParam String phoneNumber){
        return contactService.isInDoNotCallList(phoneNumber);
    }

    @DeleteMapping("/{id}")
    public void deleteContact(@PathVariable Long id){

        contactService.deleteContact(id);
    }

    @PutMapping("/{id}")
    public Contact updateContact(@PathVariable Long id, @RequestBody Contact contact){
        return contactService.updateContact(id, contact.getPhoneNumber(), contact.getReason(), contact.getSource(), contact.getNotes());

    }

    @GetMapping
    public List<Contact> getAllContacts(){
        return contactService.getAllContacts();
    }

}
