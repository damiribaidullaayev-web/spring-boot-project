package com.example.Labka.service;

import com.example.Labka.entity.ServiceType;
import com.example.Labka.repository.ServiceTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceTypeService {

    private final ServiceTypeRepository repository;

    public ServiceTypeService(ServiceTypeRepository repository) {
        this.repository = repository;
    }

    public ServiceType save(ServiceType serviceType) {
        return repository.save(serviceType);
    }

    public List<ServiceType> getAll() {
        return repository.findAll();
    }

    public Optional<ServiceType> getById(Long id) {
        return repository.findById(id);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
