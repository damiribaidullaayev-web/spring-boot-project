package com.example.Labka.service;

import com.example.Labka.dto.ServiceFieldRequest;
import com.example.Labka.dto.ServiceFieldResponse;
import com.example.Labka.entity.ServiceField;
import com.example.Labka.entity.ServiceType;
import com.example.Labka.repository.ServiceFieldRepository;
import com.example.Labka.repository.ServiceTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ServiceFieldService {

    private final ServiceFieldRepository fieldRepository;
    private final ServiceTypeRepository serviceTypeRepository;

    public ServiceFieldService(ServiceFieldRepository fieldRepository,
                               ServiceTypeRepository serviceTypeRepository) {
        this.fieldRepository = fieldRepository;
        this.serviceTypeRepository = serviceTypeRepository;
    }

    public ServiceFieldResponse create(ServiceFieldRequest req) {
        ServiceType st = serviceTypeRepository.findById(req.getServiceTypeId())
                .orElseThrow(() -> new RuntimeException("ServiceType not found: " + req.getServiceTypeId()));

        ServiceField field = new ServiceField();
        field.setServiceType(st);
        field.setLabel(req.getLabel());
        field.setFieldType(req.getFieldType());
        field.setRequired(req.getRequired());
        field.setFieldOrder(req.getFieldOrder());

        field = fieldRepository.save(field);

        return mapToResponse(field);
    }

    public ServiceFieldResponse update(Long id, ServiceFieldRequest req) {
        ServiceField field = fieldRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Field not found: " + id));

        ServiceType st = serviceTypeRepository.findById(req.getServiceTypeId())
                .orElseThrow(() -> new RuntimeException("ServiceType not found: " + req.getServiceTypeId()));

        field.setServiceType(st);
        field.setLabel(req.getLabel());
        field.setFieldType(req.getFieldType());
        field.setRequired(req.getRequired());
        field.setFieldOrder(req.getFieldOrder());

        field = fieldRepository.save(field);
        return mapToResponse(field);
    }

    public List<ServiceFieldResponse> getByServiceType(Long serviceTypeId) {
        return fieldRepository.findByServiceType_IdOrderByFieldOrder(serviceTypeId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public void delete(Long id) {
        fieldRepository.deleteById(id);
    }

    private ServiceFieldResponse mapToResponse(ServiceField field) {
        return new ServiceFieldResponse(
                field.getId(),
                field.getLabel(),
                field.getFieldType(),
                field.getRequired(),
                field.getFieldOrder(),
                field.getServiceType().getId()
        );
    }
}
