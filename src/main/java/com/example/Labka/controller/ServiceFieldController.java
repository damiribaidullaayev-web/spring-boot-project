package com.example.Labka.controller;

import com.example.Labka.dto.ServiceFieldRequest;
import com.example.Labka.dto.ServiceFieldResponse;
import com.example.Labka.service.ServiceFieldService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/service-fields")
public class ServiceFieldController {

    private final ServiceFieldService fieldService;

    public ServiceFieldController(ServiceFieldService fieldService) {
        this.fieldService = fieldService;
    }

    @GetMapping("/type/{typeId}")
    public List<ServiceFieldResponse> getByServiceType(@PathVariable Long typeId) {
        return fieldService.getByServiceType(typeId);
    }

    @PostMapping
    public ServiceFieldResponse create(@RequestBody ServiceFieldRequest req) {
        return fieldService.create(req);
    }

    @PutMapping("/{id}")
    public ServiceFieldResponse update(@PathVariable Long id, @RequestBody ServiceFieldRequest req) {
        return fieldService.update(id, req);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        fieldService.delete(id);
    }
}
