package com.challenge.api.controller;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImp;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/**
 * Fill in the missing aspects of this Spring Web REST Controller. Don't forget to add a Service layer.
 */
@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    /**
     * @implNote Need not be concerned with an actual persistence layer. Generate mock Employee models as necessary.
     * @return One or more Employees.
     */
    // Returns an unfiltered mock employee list
    @GetMapping
    public List<Employee> getAllEmployees() {

        EmployeeImp e1 = new EmployeeImp();
        e1.setUuid(UUID.randomUUID());
        e1.setFirstName("Ada");
        e1.setLastName("Lovelace");
        e1.setFullName("Ada Lovelace");
        e1.setSalary(100000);
        e1.setAge(27);
        e1.setJobTitle("Software Engineer");

        EmployeeImp e2 = new EmployeeImp();
        e2.setUuid(UUID.randomUUID());
        e2.setFirstName("Michael");
        e2.setLastName("Jordan");
        e2.setFullName("Michael Jordan");
        e2.setSalary(130000);
        e2.setAge(32);
        e2.setJobTitle("Senior Engineer");

        return List.of(e1, e2);
    }

    /**
     * @implNote Need not be concerned with an actual persistence layer. Generate mock Employee model as necessary.
     * @param uuid Employee UUID
     * @return Requested Employee if exists
     */
    // Finds one employee by UUID
    @GetMapping("/{uuid}")
    public Employee getEmployeeByUuid(@PathVariable UUID uuid) {
        for (Employee employee : getAllEmployees()) {
            if (employee.getUuid().equals(uuid)) {
                return employee;
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found: " + uuid);
    }

    /**
     * @implNote Need not be concerned with an actual persistence layer.
     * @param requestBody hint!
     * @return Newly created Employee
     */
    // Checks required fields, generates UUID, and returns the newly created employee
    // Required fields: firstName, lastName, age (>= 18)
    @PostMapping
    public Employee createEmployee(@RequestBody EmployeeImp requestBody) {
        if (requestBody.getFirstName() == null || requestBody.getLastName() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "firstName and lastName are required");
        }

        if (requestBody.getAge() == null || requestBody.getAge() < 18) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "age must be 18 or older");
        }

        requestBody.setUuid(UUID.randomUUID());

        if (requestBody.getFullName() == null || requestBody.getFullName().isBlank()) {
            requestBody.setFullName(requestBody.getFirstName() + " " + requestBody.getLastName());
        }

        return requestBody;
    }
}
