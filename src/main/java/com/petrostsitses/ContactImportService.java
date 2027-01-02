package com.petrostsitses;

import org.springframework.stereotype.Service;




@Service
public class ContactImportService {
    private final ContactService contactService;

    public ContactImportService(ContactService contactService){
        this.contactService = contactService;
    }

    public void importContacts(String text){
        ContactSource source = ContactSource.OTHER;
        for(String line: text.lines().toList()) {
            if(line.isBlank()){
                continue;
            }
            if(Character.isDigit(line.charAt(0))){
                String parts []= line.split(" ", 2);
                String notes = "";
                if(parts.length > 1){
                    notes = parts[1];
                }
                DoNotCallReason reason = findReason(notes);
                if(contactService.isInDoNotCallList(parts[0])){
                    System.out.println("Υπάρχει ήδη:" + line);
                    continue;
                }
                contactService.addContact(parts[0],reason,source,notes);

            }
            else{
                source = findSource(line);
            }

        }

    }

    private ContactSource findSource(String header){
        String lower = header.toLowerCase();
        if(lower.contains("facebook")){
            return ContactSource.FACEBOOK;
        }
        if(lower.contains("spitogatos")){
            return ContactSource.SPITOGATOS;
        }
        if(lower.contains("χρυσ")){
            return ContactSource.XRYSI_EYKAIRIA;
        }
        if(lower.contains("αφισ") || lower.contains("αφίσ")){
            return ContactSource.STREET_SIGN;
        }
        else{
            return ContactSource.OTHER;
        }
    }

    private DoNotCallReason findReason(String notes){
        String lower = notes.toLowerCase();
        if(lower.contains("ενδιαφ")){
            return DoNotCallReason.NOT_INTERESTED;
        }
        if(lower.contains("αλλο") || lower.contains("άλλο")){
            return DoNotCallReason.OTHER_AGENT;
        }
        if(lower.contains("νοικι")){
            return DoNotCallReason.RENTED;
        }
        if(lower.contains("πουληθ") || lower.contains("πουλήθ")){
            return DoNotCallReason.SOLD;
        }
        else{
            return DoNotCallReason.OTHER;
        }
    }


}
