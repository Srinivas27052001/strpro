package com.example.Storedprocedures;


import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeRowMapper implements RowMapper<Employee> {

    @Override
    public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {

        Employee employee = new Employee();

        employee.setEmpId(rs.getLong("EMP_ID"));
        employee.setFirstName(rs.getString("FIRST_NAME"));
        employee.setLastName(rs.getString("LAST_NAME"));
        employee.setEmail(rs.getString("EMAIL"));
        employee.setPhoneNumber(rs.getString("PHONE_NUMBER"));
        employee.setGender(rs.getString("GENDER"));

        if (rs.getDate("DATE_OF_BIRTH") != null)
            employee.setDateOfBirth(rs.getDate("DATE_OF_BIRTH").toLocalDate());

        if (rs.getDate("HIRE_DATE") != null)
            employee.setHireDate(rs.getDate("HIRE_DATE").toLocalDate());

        employee.setJobTitle(rs.getString("JOB_TITLE"));
        employee.setDepartment(rs.getString("DEPARTMENT"));
        employee.setSalary(rs.getBigDecimal("SALARY"));
        employee.setBonus(rs.getBigDecimal("BONUS"));
        employee.setManagerId(rs.getLong("MANAGER_ID"));
        employee.setCity(rs.getString("CITY"));
        employee.setState(rs.getString("STATE"));
        employee.setCountry(rs.getString("COUNTRY"));
        employee.setZipCode(rs.getString("ZIP_CODE"));
        employee.setStatus(rs.getString("STATUS"));
        employee.setExperienceYears(rs.getInt("EXPERIENCE_YEARS"));

        if (rs.getDate("CREATED_DATE") != null)
            employee.setCreatedDate(rs.getDate("CREATED_DATE").toLocalDate());

        return employee;
    }
}