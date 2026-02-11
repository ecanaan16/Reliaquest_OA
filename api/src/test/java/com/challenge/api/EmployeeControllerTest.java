package com.challenge.api.controller;

import static org.junit.jupiter.api.Assertions.*;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImp;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

class EmployeeControllerTest {

    private final EmployeeController controller = new EmployeeController();

    @Test
    void getAllEmployees_returnsUnfilteredList() {
        assertEquals(2, controller.getAllEmployees().size());
    }

    @Test
    void createEmployee_validRequest_setsUuidAndFullName() {
        EmployeeImp req = new EmployeeImp();
        req.setFirstName("Jane");
        req.setLastName("Doe");
        req.setAge(22);

        Employee created = controller.createEmployee(req);

        assertNotNull(created.getUuid());
        assertEquals("Jane Doe", created.getFullName());
    }

    @Test
    void createEmployee_missingName_throwsBadRequest() {
        EmployeeImp req = new EmployeeImp();
        req.setAge(22);

        ResponseStatusException ex = assertThrows(ResponseStatusException.class, () -> controller.createEmployee(req));

        assertEquals(HttpStatus.BAD_REQUEST, ex.getStatusCode());
    }

    @Test
    void createEmployee_underAge_throwsBadRequest() {
        EmployeeImp req = new EmployeeImp();
        req.setFirstName("Jane");
        req.setLastName("Doe");
        req.setAge(17);

        ResponseStatusException ex = assertThrows(ResponseStatusException.class, () -> controller.createEmployee(req));

        assertEquals(HttpStatus.BAD_REQUEST, ex.getStatusCode());
    }

    @Test
    void getEmployeeByUuid_notFound_throwsNotFound() {
        UUID unknown = UUID.randomUUID();

        ResponseStatusException ex =
                assertThrows(ResponseStatusException.class, () -> controller.getEmployeeByUuid(unknown));

        assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
    }
}
