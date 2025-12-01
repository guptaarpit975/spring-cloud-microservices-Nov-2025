package com.example.addressservice.persistence;

import com.example.addressservice.model.Address;
import com.example.addressservice.service.AddressStore;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.Map;

@Component
public class DataLoader implements ApplicationRunner {

    private final AddressStore addStore;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public DataLoader(AddressStore addStore) {
        this.addStore = addStore;
    }

    @Override
    public void run(ApplicationArguments args) {
        try {
            File file = new File("address.json");
            if (file.exists()) {
                Map<Long, Address> loadedData = objectMapper.readValue(
                        file, new TypeReference<Map<Long, Address>>() {});
                addStore.getAddressMap().putAll(loadedData);
                addStore.setInitialValueOfCounterOnStartup();
                System.out.println("✅ Address data loaded from address.json");
                System.out.println("No. of Address records = " + loadedData.size());
            } else {
                System.out.println("ℹ️ No existing Addresses data found. Starting fresh.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

