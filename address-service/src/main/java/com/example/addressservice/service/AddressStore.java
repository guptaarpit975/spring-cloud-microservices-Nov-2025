package com.example.addressservice.service;

import com.example.addressservice.constant.Constants;
import com.example.addressservice.model.Address;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class AddressStore {

    private Map<Long, Address> addressMap = new HashMap<>();
    private long addIdCounter = 0;

    public void setInitialValueOfCounterOnStartup() {
        addIdCounter = addressMap.keySet().stream()
                .max(Comparator.comparing(Function.identity()))
                .get();
    }

    public synchronized long incrementAndGetCounterValue() {
        return ++addIdCounter;
    }

    public void addAddress(Address add) {
        addressMap.put(add.getAddressId(), add);
    }

    public Address getAddressById(long pId) {
        return addressMap.get(pId);
    }

    public String deleteAddressById(long addId) {
        if(addressMap.containsKey(addId)) {
            addressMap.remove(addId);
            return Constants.DELETE_SUCCESS;
        } else {
            return Constants.DELETE_RECORD_NOT_FOUND;
        }
    }

    public Map<Long, Address> getAddressMap() {
        return this.addressMap;
    }

}
