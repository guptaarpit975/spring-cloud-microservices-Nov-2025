package com.example.personwebapp.persistence;

import com.example.personwebapp.service.PersonStore;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class DataSaver {

    private final PersonStore personStore;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public DataSaver(PersonStore personStore) {
        this.personStore = personStore;
    }

    @PreDestroy
    public void saveDataOnShutdown() {
        try {
            objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File("persons.json"), personStore.getPersonsMap());
            System.out.println("✅ Persons data saved to employees.json");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

