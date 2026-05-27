package com.example.ems;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
public class EmployeeController {

    @Autowired
    JdbcTemplate jdbcTemplate;

    @PostMapping("/add")
    public String addEmployee(@RequestBody Employee employee) {

        String sql = "INSERT INTO employee(name,email,department) VALUES(?,?,?)";

        jdbcTemplate.update(
                sql,
                employee.getName(),
                employee.getEmail(),
                employee.getDepartment()
        );

        return "Employee Added";
    }

    @GetMapping("/all")
    public List<Employee> getAll() {

        String sql = "SELECT * FROM employee";

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department")
                )
        );
    }

    @PutMapping("/update/{id}")
    public String updateEmployee(@PathVariable int id,
                                 @RequestBody Employee employee) {

        String sql = "UPDATE employee SET name=?, email=?, department=? WHERE id=?";

        jdbcTemplate.update(
                sql,
                employee.getName(),
                employee.getEmail(),
                employee.getDepartment(),
                id
        );

        return "Employee Updated";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable int id) {

        String sql = "DELETE FROM employee WHERE id=?";

        jdbcTemplate.update(sql, id);

        return "Employee Deleted";
    }

}