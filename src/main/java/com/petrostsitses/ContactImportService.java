package com.petrostsitses;

import org.springframework.stereotype.Service;




@Service
public class ContactImportService {

    public void importContacts(String text){
        ContactSource source = ContactSource.OTHER;
        for(String line: text.lines().toList()) {
            if(line.isBlank()){
                continue;
            }
            if(Character.isDigit(line.charAt(0))){
                String parts []= line.split(" ", 2);
                System.out.println("ΤΗΛΕΦΩΝΟ: " + parts[0]);
                System.out.println("Σημειώσεις: " + parts[1]);
                System.out.println("Πηγή: " + source);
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
}
