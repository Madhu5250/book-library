package com.examly.springapp.service;

import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.WarehouseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WarehouseServiceImpl implements WarehouseService {

    @Autowired
    private WarehouseRepo warehouseRepo;

    @Override
    public Warehouse addWarehouse(Warehouse warehouse) {
        return warehouseRepo.save(warehouse);
    }

    @Override
    public List<Warehouse> getAllWarehouses() {
        return warehouseRepo.findAll();
    }

    @Override
    public Optional<Warehouse> getWarehouseById(Long id) {
        return warehouseRepo.findById(id);
    }

    @Override
    public Warehouse updateWarehouse(Long id, Warehouse warehouse) {
        return warehouseRepo.findById(id).map(existing -> {
            existing.setName(warehouse.getName());
            existing.setLocation(warehouse.getLocation());
            return warehouseRepo.save(existing);
        }).orElse(null);
    }

    @Override
    public List<Warehouse> getWarehousesByLocation(String location) {
        return warehouseRepo.findByLocation(location);
    }

    @Override
    public List<Warehouse> getWarehousesByLocationAndName(String location, String name) {
        return warehouseRepo.findByLocationAndName(location, name);
    }
}
