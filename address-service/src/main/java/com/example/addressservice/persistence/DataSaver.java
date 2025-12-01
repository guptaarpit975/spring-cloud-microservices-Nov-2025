package com.example.addressservice.persistence;

import com.example.addressservice.service.AddressStore;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class DataSaver {

    private final AddressStore addStore;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public DataSaver(AddressStore addStore) {
        this.addStore = addStore;
    }

    @PreDestroy
    public void saveDataOnShutdown() {
        try {
            objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File("address.json"), addStore.getAddressMap());
            System.out.println("✅ Address data saved to address.json");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

