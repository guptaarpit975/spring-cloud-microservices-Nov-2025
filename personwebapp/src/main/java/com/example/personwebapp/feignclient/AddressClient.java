package com.example.personwebapp.feignclient;

import com.example.personwebapp.model.Address;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name="address-service", fallback = AddressClientFallback.class)
public interface AddressClient {

    @PostMapping("/address/addNew")
    Address addNewAdressForPerson(@RequestBody Address address);

    @GetMapping("/address/id/{addressId}")
    Address getAddressForPerson(@PathVariable("addressId") long addressId);

    @DeleteMapping("address/id/{addressId}")
    String deleteAddressById(@PathVariable("addressId") long addressId);
}
