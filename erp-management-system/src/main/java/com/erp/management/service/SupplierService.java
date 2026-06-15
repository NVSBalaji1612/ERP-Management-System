package com.erp.management.service;

import com.erp.management.entity.Supplier;
import com.erp.management.repository.SupplierRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierService {

    private final SupplierRepository supplierRepository;

    public SupplierService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    public Supplier saveSupplier(Supplier supplier){
        return supplierRepository.save(supplier);
    }

    public List<Supplier> getAllSuppliers(){
        return supplierRepository.findAll();
    }

    public void deleteSupplier(Long id){
        supplierRepository.deleteById(id);
    }

    public long getSupplierCount(){
        return supplierRepository.count();
    }
}