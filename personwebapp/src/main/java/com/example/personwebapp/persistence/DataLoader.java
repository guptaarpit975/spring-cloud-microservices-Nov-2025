package com.example.personwebapp.persistence;

import com.example.personwebapp.model.Person;
import com.example.personwebapp.service.PersonStore;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.Map;

@Component
public class DataLoader implements ApplicationRunner {

    private final PersonStore personStore;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public DataLoader(PersonStore personStore) {
        this.personStore = personStore;
    }

    @Override
    public void run(ApplicationArguments args) {
        try {
            File file = new File("persons.json");
            if (file.exists()) {
                Map<Long, Person> loadedData = objectMapper.readValue(
                        file, new TypeReference<Map<Long, Person>>() {});
                personStore.getPersonsMap().putAll(loadedData);
                personStore.setInitialValueOfCounterOnStartup();
                System.out.println("✅ Persons data loaded from employees.json");
                System.out.println("No. of Person records = " + loadedData.size());
            } else {
                System.out.println("ℹ️ No existing employee data found. Starting fresh.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

