package com.example.Storedprocedures;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @GetMapping("/{department}")
    public List<Employee> getEmployees(
            @PathVariable String department, @RequestParam int page,@RequestParam int size) {

        return service.getEmployees(department,page,size);
    }
}