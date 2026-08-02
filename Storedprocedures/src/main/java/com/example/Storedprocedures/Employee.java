package com.example.Storedprocedures;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Employee {

    private Long empId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String gender;
    private LocalDate dateOfBirth;
    private LocalDate hireDate;
    private String jobTitle;
    private String department;
    private BigDecimal salary;
    private BigDecimal bonus;
    private Long managerId;
    private String city;
    private String state;
    private String country;
    private String zipCode;
    private String status;
    private Integer experienceYears;
    private LocalDate createdDate;

    // getters and setters
}