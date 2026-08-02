package com.example.Storedprocedures;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Repository
public class EmployeeRepository {

    @Autowired
    private DataSource dataSource;

    @Autowired
    private JdbcTemplate jdbcTemplate;


    public List<Employee> getEmployeesByDepartment(String department) {

        List<Employee> employees = new ArrayList<>();

        String procedure = "{call TOGETALLEMPLOYEEBYDEPT(?, ?)}";

        try (
                Connection connection = dataSource.getConnection();
                CallableStatement cs = connection.prepareCall(procedure)
        ) {

            // IN Parameter
            cs.setString(1, department);

            // OUT SYS_REFCURSOR
            cs.registerOutParameter(2,  Types.REF_CURSOR);

            cs.execute();

            ResultSet rs = (ResultSet) cs.getObject(2);

            while (rs.next()) {

                Employee employee = new Employee();

                employee.setEmpId(rs.getLong("EMP_ID"));
                employee.setFirstName(rs.getString("FIRST_NAME"));
                employee.setLastName(rs.getString("LAST_NAME"));
                employee.setEmail(rs.getString("EMAIL"));
                employee.setPhoneNumber(rs.getString("PHONE_NUMBER"));
                employee.setGender(rs.getString("GENDER"));

                Date dob = rs.getDate("DATE_OF_BIRTH");
                if (dob != null) {
                    employee.setDateOfBirth(dob.toLocalDate());
                }

                Date hireDate = rs.getDate("HIRE_DATE");
                if (hireDate != null) {
                    employee.setHireDate(hireDate.toLocalDate());
                }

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

                Date created = rs.getDate("CREATED_DATE");
                if (created != null) {
                    employee.setCreatedDate(created.toLocalDate());
                }

                employees.add(employee);
            }

            rs.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return employees;
    }


    public List<Employee> getEmployees(String department, int page, int size) {

        SimpleJdbcCall simpleJdbcCall = new SimpleJdbcCall(jdbcTemplate)
                .withProcedureName("TOGETALLEMPLOYEEBYDEPT")
                .withoutProcedureColumnMetaDataAccess()
                .declareParameters(    new SqlParameter("DEPART", Types.VARCHAR),
                        new SqlParameter("P_PAGE", Types.NUMERIC),
                        new SqlParameter("P_SIZE", Types.NUMERIC),

                        new SqlParameter("DEPART", Types.VARCHAR),
                        new SqlOutParameter(
                                "RESULT",
                                Types.REF_CURSOR,
                                new EmployeeRowMapper()
                        )
                );

        SqlParameterSource inputParams =
                new MapSqlParameterSource()
                        .addValue("DEPART", department)
            .addValue("P_PAGE", page)
                .addValue("P_SIZE", size);

        Map<String, Object> output =
                simpleJdbcCall.execute(inputParams);

        return (List<Employee>) output.get("RESULT");
    }
}