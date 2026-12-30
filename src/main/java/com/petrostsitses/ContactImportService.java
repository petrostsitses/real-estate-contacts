package com.petrostsitses;

import org.springframework.stereotype.Service;

@Service
public class ContactImportService {

    public void importContacts(String text){
        for(String line: text.lines().toList()) {
            System.out.println(line);
        }

    }
}
