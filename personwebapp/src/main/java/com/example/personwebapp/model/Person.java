package com.example.personwebapp.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Person {
    long personId;
    String firstName;
    String lastName;
    String dateOfBirth;
    String gender;
    List<Long> adressIds;
}
