package com.atakanunlu.SpringDepartmant.service;

import com.atakanunlu.SpringDepartmant.dto.DepartmentDTO;
import com.atakanunlu.SpringDepartmant.entity.Department;
import com.atakanunlu.SpringDepartmant.exception.ResourceNotFoundException;
import com.atakanunlu.SpringDepartmant.repository.DepartmentRepository;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DepartmentService {
    
    private final DepartmentRepository repository;
    private final ModelMapper modelMapper;

    public DepartmentService(DepartmentRepository repository, ModelMapper modelMapper) {
        this.repository = repository;
        this.modelMapper = modelMapper;
    }


    public Optional<DepartmentDTO> getDepartmentById(Long id) {

        return repository
                .findById(id)
                .map(department -> modelMapper
                        .map(department,DepartmentDTO.class));


    }

    public List<DepartmentDTO> getAllDepartment() {

        List<Department> departments = repository.findAll();

        return departments.stream()
                .map(department -> modelMapper
                        .map(department,DepartmentDTO.class))
                .collect(Collectors.toList());

    }

    public DepartmentDTO createdNewDepartment(DepartmentDTO inputDepartment) {

        Department toSaveEntity = modelMapper.map(inputDepartment,Department.class);

        Department savedDepartmentEntity = repository.save(toSaveEntity);

        return modelMapper.map(savedDepartmentEntity,DepartmentDTO.class);

    }

    public DepartmentDTO updatedDepartment(Long id,DepartmentDTO departmentDTO) {

        isExistById(id);

        Department department = modelMapper.map(departmentDTO,Department.class);

        department.setId(id);

        Department savedDepartmentEntity = repository.save(department);
        return modelMapper.map(savedDepartmentEntity , DepartmentDTO.class);

    }

    public void isExistById(Long id){

        boolean exist = repository.existsById(id);
        if (!exist) throw new ResourceNotFoundException("Department not found id: " + id);

    }

    public boolean deletedDepartment(Long id) {

        isExistById(id);

        repository.deleteById(id);
        return true;
    }

    public DepartmentDTO updatedPartialDepartment(Map<String, Object> updates, Long id) {

        isExistById(id);

        Department department = repository.findById(id).get();

        updates.forEach((field, value) -> {
            Field fieldToBeUpdated = ReflectionUtils.findField(Department.class,field);

            fieldToBeUpdated.setAccessible(true);

            ReflectionUtils.setField(fieldToBeUpdated,department,value);

        });

        return modelMapper.map(repository.save(department),DepartmentDTO.class);

    }
}
