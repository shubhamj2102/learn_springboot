package com.practice.springboot.services;

import com.practice.springboot.dao_entities.secondary.Department;
import com.practice.springboot.respositories.secondary.DepartmentJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class DepartmentService {


    @Autowired
    private DepartmentJpaRepository departmentJpaRepository;
    public List<Department> getDepartments(){
        return departmentJpaRepository.findAll();
    }

    public void createDepartment(){
        List<Department> departments=List.of(new Department("IT",20),new Department("Finance",34));
        departmentJpaRepository.saveAll(departments);
    }
}
