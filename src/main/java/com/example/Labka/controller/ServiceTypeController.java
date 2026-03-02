package com.example.Labka.controller;

import com.example.Labka.dto.ServiceTypeDto;
import com.example.Labka.entity.ServiceType;
import com.example.Labka.service.ServiceTypeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/service-types")
public class ServiceTypeController {

    private final ServiceTypeService service;

    public ServiceTypeController(ServiceTypeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ServiceTypeDto> create(@RequestBody ServiceTypeDto dto) {
        ServiceType st = new ServiceType();
        st.setName(dto.getName());
        st.setDescription(dto.getDescription());
        st.setIsActive(dto.getIsActive());
        ServiceType saved = service.save(st);
        return ResponseEntity.ok(new ServiceTypeDto(saved.getId(), saved.getName(), saved.getDescription(), saved.getIsActive()));
    }

    @GetMapping
    public ResponseEntity<List<ServiceTypeDto>> getAll() {
        List<ServiceTypeDto> list = service.getAll()
                .stream()
                .map(st -> new ServiceTypeDto(st.getId(), st.getName(), st.getDescription(), st.getIsActive()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceTypeDto> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(st -> new ServiceTypeDto(st.getId(), st.getName(), st.getDescription(), st.getIsActive()))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
