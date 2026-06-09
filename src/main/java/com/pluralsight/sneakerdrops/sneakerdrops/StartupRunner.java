package com.pluralsight.sneakerdrops.sneakerdrops;

import com.pluralsight.sneakerdrops.sneakerdrops.service.DropService;
import com.pluralsight.sneakerdrops.sneakerdrops.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private final DropService dropService;
    private final InventoryService inventoryService;

    @Autowired
    public StartupRunner(DropService dropService, InventoryService inventoryService) {
        this.dropService = dropService;
        this.inventoryService = inventoryService;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println(dropService.getStatus());
        System.out.println(inventoryService.getInventory());
    }
}
