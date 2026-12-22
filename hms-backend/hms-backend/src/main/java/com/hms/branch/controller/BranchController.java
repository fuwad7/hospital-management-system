
package com.hms.branch.controller;

import com.hms.branch.dto.BranchResponse;
import com.hms.branch.entity.Branch;
import com.hms.branch.service.BranchService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/branches")
@CrossOrigin(origins = "http://localhost:4200")
public class BranchController {

    private final BranchService branchService;

    public BranchController(BranchService branchService) {
        this.branchService = branchService;
    }

    // Get all branches
    @GetMapping
    public ResponseEntity<List<BranchResponse>> getAllBranches() {
        return ResponseEntity.ok(branchService.getAllBranches());
    }

    // Get branch by ID
    @GetMapping("/{id}")
    public ResponseEntity<BranchResponse> getBranchById(
            @PathVariable Long id) {
        return ResponseEntity.ok(branchService.getBranchById(id));
    }

    // Get branches by hospital ID
    @GetMapping("/hospital/{hospitalId}")
    public ResponseEntity<List<BranchResponse>> getBranchesByHospital(
            @PathVariable Long hospitalId) {
        return ResponseEntity.ok(
                branchService.getBranchesByHospital(hospitalId));
    }

    // Create branch under a hospital
    @PostMapping("/hospital/{hospitalId}")
    public ResponseEntity<BranchResponse> createBranch(
            @PathVariable Long hospitalId,
            @RequestBody Branch branch) {

        BranchResponse savedBranch =
                branchService.createBranch(hospitalId, branch);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedBranch);
    }

    // Update branch
    @PutMapping("/{id}")
    public ResponseEntity<BranchResponse> updateBranch(
            @PathVariable Long id,
            @RequestBody Branch branch) {

        return ResponseEntity.ok(
                branchService.updateBranch(id, branch));
    }

    // Deactivate branch
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<BranchResponse> deactivateBranch(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                branchService.deactivateBranch(id));
    }
}