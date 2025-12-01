package com.example.personwebapp.service;

import com.example.personwebapp.model.Person;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class PersonStore {
    private Map<Long, Person> pMap = new HashMap<>();
    private long pIdCounter = 0;

    public long getCounterValue() {
        return pIdCounter;
    }

    public void setInitialValueOfCounterOnStartup() {
        pIdCounter = pMap.keySet().stream()
                .max(Comparator.comparing(Function.identity()))
                .get();
    }

    public synchronized long incrementAndGetCounterValue() {
        return ++pIdCounter;
    }

    public void addPerson(Person p) {
        pMap.put(p.getPersonId(), p);
    }

    public Person getPersonById(long pId) {
        return pMap.get(pId);
    }

    public String deletePersonById(long pId) {
        if(pMap.containsKey(pId)) {
            pMap.remove(pId);
            return "SUCCESS";
        } else {
            return "PERSON ID NOT FOUND";
        }
    }

    public Map<Long, Person> getPersonsMap() {
        return this.pMap;
    }
}
