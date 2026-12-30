package com.petrostsitses;

import org.springframework.stereotype.Service;

@Service
public class ContactImportService {

    public void importContacts(String text){
        for(String line: text.lines().toList()) {
            if(line.isBlank()){
                continue;
            }
            if(Character.isDigit(line.charAt(0))){
                System.out.println("ΤΗΛΕΦΩΝΟ: " + line);
            }
            else{
                System.out.println("ΕΠΙΚΕΦΑΛΙΔΑ: " + line);
            }

        }

    }
}
