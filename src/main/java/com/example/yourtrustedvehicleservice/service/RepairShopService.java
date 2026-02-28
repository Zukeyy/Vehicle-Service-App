package com.example.yourtrustedvehicleservice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.yourtrustedvehicleservice.entity.RepairShop;
import com.example.yourtrustedvehicleservice.repository.RepairShopRepository;

@Service
public class RepairShopService {
    @Autowired
    private RepairShopRepository repairShopRepository;

    public List<RepairShop> getAllRepairShops() {
        return repairShopRepository.findAll();
    }

    public Optional<RepairShop> getRepairShopById(Long id) {
        return repairShopRepository.findById(id);
    }

    public RepairShop createRepairShop(RepairShop repairShop) {
        return repairShopRepository.save(repairShop);
    }

    public RepairShop updateRepairShop(Long id, RepairShop updatedRepairShop) {
        Optional<RepairShop> existingRepairShop = repairShopRepository.findById(id);
        if (existingRepairShop.isPresent()) {
            RepairShop repairShop = existingRepairShop.get();
            repairShop.setName(updatedRepairShop.getName());
            repairShop.setLocation(updatedRepairShop.getLocation());
            repairShop.setServices(updatedRepairShop.getServices());
            repairShop.setRating(updatedRepairShop.getRating());
            repairShop.setMaintenanceTips(updatedRepairShop.getMaintenanceTips());
            return repairShopRepository.save(repairShop);
        }
        return null;
    }

    public boolean deleteRepairShop(Long id) {
        if (repairShopRepository.existsById(id)) {
            repairShopRepository.deleteById(id);
            return true;
        }
        return false;
    }
}

