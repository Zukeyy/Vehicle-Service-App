package com.example.yourtrustedvehicleservice.controller;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.yourtrustedvehicleservice.entity.RepairShop;
import com.example.yourtrustedvehicleservice.service.RepairShopService;

@RestController
@RequestMapping("/repairshops")
public class RepairShopController {
    @Autowired
    private RepairShopService repairShopService;

    @GetMapping
    public List<RepairShop> getAllRepairShops() {
        return repairShopService.getAllRepairShops();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RepairShop> getRepairShopById(@PathVariable Long id) {
        Optional<RepairShop> repairShop = repairShopService.getRepairShopById(id);
        return repairShop.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public RepairShop createRepairShop(@RequestBody RepairShop repairShop) {
        return repairShopService.createRepairShop(repairShop);
    }

     @PutMapping("/{id}")
    public ResponseEntity<RepairShop> updateRepairShop(@PathVariable Long id, @RequestBody RepairShop updatedRepairShop) {
        RepairShop repairShop = repairShopService.updateRepairShop(id, updatedRepairShop);
        return repairShop != null ? ResponseEntity.ok(repairShop) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRepairShop(@PathVariable Long id) {
        boolean deleted = repairShopService.deleteRepairShop(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}

