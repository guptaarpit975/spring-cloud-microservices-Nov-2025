package com.example.personwebapp.controller;

import com.example.personwebapp.model.Person;
import com.example.personwebapp.model.PersonInput;
import com.example.personwebapp.model.PersonOutput;
import com.example.personwebapp.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.loadbalancer.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/person")
public class PersonController {

    @Autowired
    private PersonService personService;

    @GetMapping("/id/{personId}")
    @PreAuthorize("hasAuthority('SCOPE_person.read')")
    public ResponseEntity<?> getPersonById(@PathVariable("personId") long personId) {
        System.out.println("PersonController - Received request to retreive Person by Id");
        Person p = personService.getPersonById(personId);
        if(p != null) {
            return ResponseEntity.ok(p);
        } else {
            //return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("No Person could be found with the given Id");
        }
    }

    @GetMapping("/detailed/id/{personId}")
    public ResponseEntity<?> getDetailedPersonById(@PathVariable("personId") long personId) {
        PersonOutput p = personService.getDetailedPersonById(personId);
        if(p != null) {
            return ResponseEntity.ok(p);
        } else {
            //return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("No Person could be found with the given Id");
        }
    }

    @PostMapping("/create")
    @PreAuthorize("hasAuthority('SCOPE_person.write')")
    public ResponseEntity<Person> createPersonRecord(@RequestBody PersonInput person) {
        Person p =  personService.addNewPersonRecordInMemory(person);
        return ResponseEntity.ok(p);
    }

    @DeleteMapping("/delete/id/{personId}")
    public ResponseEntity<String> deletePersonById(@PathVariable("personId") long personId) {
        String responseMsg = personService.deletePersonById(personId);
        return ResponseEntity.ok(responseMsg);
    }
}
