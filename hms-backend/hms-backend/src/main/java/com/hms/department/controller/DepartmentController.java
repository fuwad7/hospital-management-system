
package com.hms.department.controller;

import com.hms.department.dto.DepartmentResponse;
import com.hms.department.entity.Department;
import com.hms.department.service.DepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@CrossOrigin(origins = "http://localhost:4200")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    // Get all departments
    @GetMapping
    public ResponseEntity<List<DepartmentResponse>> getAllDepartments() {
        return ResponseEntity.ok(
                departmentService.getAllDepartments());
    }

    // Get department by ID
    @GetMapping("/{id}")
    public ResponseEntity<DepartmentResponse> getDepartmentById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                departmentService.getDepartmentById(id));
    }

    // Get departments by branch ID
    @GetMapping("/branch/{branchId}")
    public ResponseEntity<List<DepartmentResponse>> getDepartmentsByBranch(
            @PathVariable Long branchId) {
        return ResponseEntity.ok(
                departmentService.getDepartmentsByBranch(branchId));
    }

    // Create department under a branch
    @PostMapping("/branch/{branchId}")
    public ResponseEntity<DepartmentResponse> createDepartment(
            @PathVariable Long branchId,
            @RequestBody Department department) {

        DepartmentResponse savedDepartment =
                departmentService.createDepartment(
                        branchId, department);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedDepartment);
    }

    // Update department
    @PutMapping("/{id}")
    public ResponseEntity<DepartmentResponse> updateDepartment(
            @PathVariable Long id,
            @RequestBody Department department) {

        return ResponseEntity.ok(
                departmentService.updateDepartment(id, department));
    }

    // Deactivate department
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<DepartmentResponse> deactivateDepartment(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                departmentService.deactivateDepartment(id));
    }
}