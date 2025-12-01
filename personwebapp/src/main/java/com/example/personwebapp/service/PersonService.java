package com.example.personwebapp.service;

import com.example.personwebapp.feignclient.AddressClient;
import com.example.personwebapp.model.Address;
import com.example.personwebapp.model.Person;
import com.example.personwebapp.model.PersonInput;
import com.example.personwebapp.model.PersonOutput;
import com.example.personwebapp.util.PersonUtil;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PersonService {

    @Autowired
    PersonStore personStore;

    @Autowired
    AddressClient addressClient;

    @Autowired
    PersonUtil personUtil;

    public Person addNewPersonRecordInMemory(PersonInput p) {
        long pId = personStore.incrementAndGetCounterValue();
        List<Long> addressIds = new ArrayList<>();
        if(!(null == p.getAddresses()) && !p.getAddresses().isEmpty()) {
            for(Address address : p.getAddresses()) {
                Address a = addressClient.addNewAdressForPerson(address);
                addressIds.add(a.getAddressId());
            }
        }
        Person storedPerson = personUtil.mapPersonInputToPerson(p, pId, addressIds);
        personStore.addPerson(storedPerson);
        return storedPerson;
    }

    public Person getPersonById(long pId) {
        return personStore.getPersonById(pId);
    }

    public PersonOutput getDetailedPersonById(long pId) {
        //return personStore.getPersonById(pId);
        Person p = personStore.getPersonById(pId);
        if(p != null) {
            List<Long> addressIds = p.getAdressIds();
            List<Address> addresses  = new ArrayList<>();
            if(null != addressIds) {
                for (long aId : addressIds) {
                    addresses.add(addressClient.getAddressForPerson(aId));
                }
            }
            return personUtil.mapPersonToPersonOutput(p, addresses);
        }
        return null;
    }

    public String deletePersonById(long pId) {
        Person p = personStore.getPersonById(pId);
        if(p != null) {
            for (long aId : p.getAdressIds()) {
                try {
                    addressClient.deleteAddressById(aId);
                } catch (FeignException e) {
                    System.out.println("Exception in address Client. Status = " + e.status());
                    System.out.println("Exception message : " + e.getMessage());
                    throw new RuntimeException(e);
                }
            }
        }
        return personStore.deletePersonById(pId);
    }



}
