package com.atakanunlu.SpringDepartmant.controller;

import com.atakanunlu.SpringDepartmant.dto.DepartmentDTO;
import com.atakanunlu.SpringDepartmant.entity.Department;
import com.atakanunlu.SpringDepartmant.exception.ResourceNotFoundException;
import com.atakanunlu.SpringDepartmant.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/department")
public class ControllerDepartment {

    private final DepartmentService service;

    public ControllerDepartment(DepartmentService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    private ResponseEntity<DepartmentDTO> getDepartmentById(@PathVariable Long id){
        Optional<DepartmentDTO> departmentDTO = service.getDepartmentById(id);

        return departmentDTO.map(departmentDTO1 -> ResponseEntity.ok(departmentDTO1))
                .orElseThrow(() -> new ResourceNotFoundException("department not found: + " + id));

    }


    @GetMapping
    private ResponseEntity<List<DepartmentDTO>> getAllDepartment(){

        return ResponseEntity.ok(service.getAllDepartment());

    }


    @PostMapping
    private ResponseEntity<DepartmentDTO> createdNewDepartment(@RequestBody @Valid DepartmentDTO inputDepartment){

        DepartmentDTO savedDepartment = service.createdNewDepartment(inputDepartment);

        return new ResponseEntity<>(savedDepartment, HttpStatus.CREATED);

    }

    @PutMapping("/{id}")
    private ResponseEntity<DepartmentDTO> updatedDepartment(@RequestBody @Valid DepartmentDTO departmentDTO,
                                                            @PathVariable Long id){

        return ResponseEntity.ok(service.updatedDepartment(id, departmentDTO));

    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Boolean> deletedDepartment(@PathVariable Long id){

        boolean gotDeleted = service.deletedDepartment(id);
        if (gotDeleted) return ResponseEntity.ok(true);
        return ResponseEntity.notFound().build();

    }

    @PatchMapping("/{id}")
    private ResponseEntity<DepartmentDTO> updatedPartialDepartment(Map<String,Object> updates,
                                                                   @PathVariable Long id){
        DepartmentDTO departmentDTO = service.updatedPartialDepartment(updates, id);

        if (departmentDTO == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(departmentDTO);

    }

}
