package com.example.personwebapp.util;

import com.example.personwebapp.model.Address;
import com.example.personwebapp.model.Person;
import com.example.personwebapp.model.PersonInput;
import com.example.personwebapp.model.PersonOutput;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PersonUtil {

    public Person mapPersonInputToPerson(PersonInput p, long pId, List<Long> addressIds) {
        Person person = new Person(pId,
                p.getFirstName(),
                p.getLastName(),
                p.getDateOfBirth(),
                p.getGender(),
                addressIds);
        return person;
    }

    public PersonOutput mapPersonToPersonOutput(Person p, List<Address> addresses) {
        PersonOutput po = new PersonOutput(p.getPersonId(),
                p.getFirstName(),
                p.getLastName(),
                p.getDateOfBirth(),
                p.getGender(),
                addresses);
        return po;
    }
}
