package com.example.api.controller;

import com.example.api.entity.Employee;
import com.example.api.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
@Validated
@CrossOrigin(origins = "*")
@Tag(name = "Employee Management", description = "APIs for managing employee resources including CRUD operations and department/organisation queries")
public class EmployeeController {
    
    private final EmployeeService employeeService;
    
    @GetMapping
    @Operation(summary = "Get all employees", 
               description = "Retrieves a list of all employees in the system")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", 
                     description = "Successfully retrieved list of employees",
                     content = @Content(mediaType = "application/json",
                                        schema = @Schema(implementation = Employee.class)))
    })
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get employee by ID", 
               description = "Retrieves a specific employee by their unique identifier")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", 
                     description = "Successfully retrieved the employee",
                     content = @Content(mediaType = "application/json",
                                        schema = @Schema(implementation = Employee.class))),
        @ApiResponse(responseCode = "404", 
                     description = "Employee not found with the given ID",
                     content = @Content)
    })
    public ResponseEntity<Employee> getEmployeeById(
            @Parameter(description = "ID of the employee to retrieve", required = true, example = "1")
            @PathVariable Long id) {
        Employee employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employee);
    }
    
    @PostMapping
    @Operation(summary = "Create a new employee", 
               description = "Creates a new employee record in the system")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", 
                     description = "Employee successfully created",
                     content = @Content(mediaType = "application/json",
                                        schema = @Schema(implementation = Employee.class))),
        @ApiResponse(responseCode = "400", 
                     description = "Invalid employee data provided",
                     content = @Content)
    })
    public ResponseEntity<Employee> createEmployee(
            @Parameter(description = "Employee object to be created", required = true)
            @Valid @RequestBody Employee employee) {
        Employee createdEmployee = employeeService.createEmployee(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEmployee);
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update an existing employee", 
               description = "Updates an employee's information by their ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", 
                     description = "Employee successfully updated",
                     content = @Content(mediaType = "application/json",
                                        schema = @Schema(implementation = Employee.class))),
        @ApiResponse(responseCode = "404", 
                     description = "Employee not found with the given ID",
                     content = @Content),
        @ApiResponse(responseCode = "400", 
                     description = "Invalid employee data provided",
                     content = @Content)
    })
    public ResponseEntity<Employee> updateEmployee(
            @Parameter(description = "ID of the employee to update", required = true, example = "1")
            @PathVariable Long id,
            @Parameter(description = "Updated employee object", required = true)
            @Valid @RequestBody Employee employee) {
        Employee updatedEmployee = employeeService.updateEmployee(id, employee);
        return ResponseEntity.ok(updatedEmployee);
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an employee", 
               description = "Removes an employee from the system by their ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", 
                     description = "Employee successfully deleted"),
        @ApiResponse(responseCode = "404", 
                     description = "Employee not found with the given ID",
                     content = @Content)
    })
    public ResponseEntity<Void> deleteEmployee(
            @Parameter(description = "ID of the employee to delete", required = true, example = "1")
            @PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/department/{department}")
    @Operation(summary = "Get employees by department", 
               description = "Retrieves all employees working in a specific department")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", 
                     description = "Successfully retrieved employees for the department",
                     content = @Content(mediaType = "application/json",
                                        schema = @Schema(implementation = Employee.class)))
    })
    public ResponseEntity<List<Employee>> getEmployeesByDepartment(
            @Parameter(description = "Department name to filter employees", required = true, example = "Engineering")
            @PathVariable String department) {
        List<Employee> employees = employeeService.getEmployeesByDepartment(department);
        return ResponseEntity.ok(employees);
    }
    
    @GetMapping("/organisation/{organisationId}")
    @Operation(summary = "Get employees by organisation ID", 
               description = "Retrieves all employees belonging to a specific organisation")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", 
                     description = "Successfully retrieved employees for the organisation",
                     content = @Content(mediaType = "application/json",
                                        schema = @Schema(implementation = Employee.class))),
        @ApiResponse(responseCode = "404", 
                     description = "Organisation not found with the given ID",
                     content = @Content)
    })
    public ResponseEntity<List<Employee>> getEmployeesByOrganisationId(
            @Parameter(description = "Organisation ID to filter employees", required = true, example = "100")
            @PathVariable Long organisationId) {
        List<Employee> employees = employeeService.getEmployeesByOrganisationId(organisationId);
        return ResponseEntity.ok(employees);
    }
}
