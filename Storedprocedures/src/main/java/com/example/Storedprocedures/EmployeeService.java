package com.example.Storedprocedures;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    public List<Employee> getEmployees(String department,int page,int size) {
//        return repository.getEmployeesByDepartment(department);

         return repository.getEmployees( department,page,size);
    }
}