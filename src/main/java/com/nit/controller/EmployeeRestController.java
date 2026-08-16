package com.nit.controller;

import com.nit.entity.Employee;
import com.nit.models.EmployeeRequestDTO;
import com.nit.models.EmployeeResponseDTO;
import com.nit.models.EmployeeUpdateDTO;
import com.nit.service.IEmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@Tag(name = "Employee Management API", description = "API for managing employees")
@RequestMapping("/employee")
public class EmployeeRestController {

    private final IEmployeeService employeeService;

    @Autowired
    public EmployeeRestController(IEmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    @Operation(summary = "Fetch all employees", description = "Retrieve a list of all employees")
    public ResponseEntity<List<EmployeeResponseDTO>> fetchAllEmployees() {
        log.info("GET /employees - fetching all employees");
        List<EmployeeResponseDTO> employeeDTOs = employeeService.getAllEmployees();
        return ResponseEntity.ok(employeeDTOs);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Fetch employee by ID", description = "Retrieve an employee by their unique ID")
    public ResponseEntity<EmployeeResponseDTO> fetchEmployeeById(@PathVariable Long id){
        log.info("GET /employee/{id} - fetching employee by id {}", id);
        EmployeeResponseDTO responseDTO = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(responseDTO);
    }

    @PostMapping
    @Operation(summary = "Save employee", description = "Create a new employee")
    public ResponseEntity<EmployeeResponseDTO> saveEmployee(@Valid @RequestBody EmployeeRequestDTO employee){
        log.info("POST /employee - saving employee {}", employee);
        EmployeeResponseDTO savedEmployee = employeeService.saveEmployee(employee);
        return ResponseEntity.ok(savedEmployee);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update employee", description = "Update an existing employee")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(@RequestBody EmployeeUpdateDTO updateDTO, @PathVariable Long id){
        log.info("PUT /employee/{id} - saving employee {}", updateDTO);
        EmployeeResponseDTO responseDTO = employeeService.updateEmployeeBasedOnEmployeeId(updateDTO, id);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete employee", description = "Delete an existing employee by ID")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id){
        log.info("DELETE /employee/{id} - deleting employee with id {}", id);
        String response = employeeService.deleteEmployeeBasedOnEmployeeId(id);
        return ResponseEntity.ok(response);
    }

}
