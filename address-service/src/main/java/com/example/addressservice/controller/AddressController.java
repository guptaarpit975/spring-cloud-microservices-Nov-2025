package com.example.addressservice.controller;

import com.example.addressservice.constant.Constants;
import com.example.addressservice.model.Address;
import com.example.addressservice.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/address")
public class AddressController {

    @Autowired
    private AddressService addressService;

    @PostMapping("/addNew")
    public ResponseEntity<Address> createNewAddressRecord(@RequestBody Address address) {
        System.out.println("AddressController : Received request to create new Address");
        Address a = addressService.addNewAddressRecordInMemory(address);
        return ResponseEntity.ok(a);
    }

    @PostMapping("/getMany")
    public ResponseEntity<List<Address>> getMultipleAddresses(@RequestBody List<Long> addressIds) {
        List<Address> addressList = new ArrayList<>();
        for(Long addressId : addressIds) {
            addressList.add(addressService.getAddressById(addressId));
        }
        return ResponseEntity.ok(addressList);
    }

    @GetMapping("/id/{addressId}")
    public ResponseEntity<?> getAddressById(@PathVariable("addressId") long addressId) {
        System.out.println("AddressController : Received request to fetch an address");
        Address add = addressService.getAddressById(addressId);
        if(null != add) {
            return ResponseEntity.ok(add);
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Address ID does not match any record in the memory");
        }
    }

    @DeleteMapping("/id/{addressId}")
    public ResponseEntity<String> deleteAddressById(@PathVariable long addressId) {
        String response = addressService.removeAddressById(addressId);
        if(response.equals(Constants.DELETE_SUCCESS)) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(response);
        }
    }
}
