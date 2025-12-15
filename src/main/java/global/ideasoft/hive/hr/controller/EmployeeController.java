package global.ideasoft.hive.hr.controller;

import global.ideasoft.hive.hr.dto.employee.CreateEmployeeRequest;
import global.ideasoft.hive.hr.dto.employee.EmployeeDTO;
import global.ideasoft.hive.hr.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
@CrossOrigin(origins = { "http://localhost:5000",
						"http://44.200.183.80:5000"})
public class EmployeeController {

    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees() {
        return ResponseEntity.ok(employeeService.findAllEmployees());
    }

    @GetMapping("/paged")
    public ResponseEntity<Page<EmployeeDTO>> getEmployeesPaged(Pageable pageable) {
        return ResponseEntity.ok(employeeService.findAllEmployeesPaged(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable(name = "id") Long id) {
        return ResponseEntity.ok(employeeService.findEmployeeById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<EmployeeDTO>> searchEmployees(
            @RequestParam String query,
            Pageable pageable) {
        return ResponseEntity.ok(employeeService.searchEmployeesByName(query, pageable));
    }

    @GetMapping("/by-nic/{nic}")
    public ResponseEntity<EmployeeDTO> getEmployeeByNic(@PathVariable String nic) {
        return ResponseEntity.ok(employeeService.findEmployeeByNic(nic));
    }

    @GetMapping("/by-passport/{passport}")
    public ResponseEntity<EmployeeDTO> getEmployeeByPassport(@PathVariable String passport) {
        return ResponseEntity.ok(employeeService.findEmployeeByPassport(passport));
    }

    @PostMapping
    public ResponseEntity<EmployeeDTO> createEmployee(@RequestBody CreateEmployeeRequest request) {
        EmployeeDTO createdEmployee = employeeService.createEmployee(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEmployee);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDTO> updateEmployee(
            @PathVariable Long id,
            @RequestBody CreateEmployeeRequest request) {
        return ResponseEntity.ok(employeeService.updateEmployee(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable(name = "id") Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
}
