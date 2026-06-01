package com.example.controller;

import com.example.model.Employee;
import com.example.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody Map<String, String> body) {
        return service.login(
            body.get("username"), body.get("password"))
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.status(401).build());
    }

    @GetMapping("/employees")
    public List<Employee> getAll() {
        return service.getAll();
    }

    @GetMapping("/employees/{id}")
    public ResponseEntity<Employee> getById(
            @PathVariable Long id) {
        return service.getById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/employees")
    public Employee create(@RequestBody Employee emp) {
        return service.save(emp);
    }

    @PutMapping("/employees/{id}")
    public ResponseEntity<Employee> update(
            @PathVariable Long id,
            @RequestBody Employee emp) {
        emp.setId(id);
        return ResponseEntity.ok(service.save(emp));
    }

    @DeleteMapping("/employees/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok().build();
    }
}