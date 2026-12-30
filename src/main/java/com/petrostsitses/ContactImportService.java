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
                String parts []= line.split(" ", 2);
                System.out.println("ΤΗΛΕΦΩΝΟ: " + parts[0]);
                System.out.println("Σημιεώσεις: " + parts[1]);
            }
            else{
                System.out.println("ΕΠΙΚΕΦΑΛΙΔΑ: " + line);
            }

        }

    }
}
