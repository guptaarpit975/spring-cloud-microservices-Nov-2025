package com.example.addressservice.service;

import com.example.addressservice.model.Address;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AddressService {

    @Autowired
    AddressStore addressStore;

    public Address addNewAddressRecordInMemory(Address a ) {
        long pId = addressStore.incrementAndGetCounterValue();
        a.setAddressId(pId);
        addressStore.addAddress(a);
        return a;
    }

    public Address getAddressById(long aId) {
        return addressStore.getAddressById(aId);
    }

    public String removeAddressById(long aId) {
        return addressStore.deleteAddressById(aId);
    }
}
