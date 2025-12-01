package com.example.personwebapp.feignclient;

import com.example.personwebapp.model.Address;
import org.springframework.stereotype.Component;

@Component
public class AddressClientFallback implements AddressClient{

    @Override
    public Address addNewAdressForPerson(Address address) {
        return new Address(0, "DUMMY", "DUMMY", "DUMMY", "DUMMY", "DUMMY", "DUMMY");
    }

    @Override
    public Address getAddressForPerson(long addressId) {
        return new Address(0, "DUMMY", "DUMMY", "DUMMY", "DUMMY", "DUMMY", "DUMMY");
    }

    @Override
    public String deleteAddressById(long addressId) {
        return "Fallback Response - Service Unavailable";
    }
}
