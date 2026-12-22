
package com.hms.department.service;

import com.hms.branch.entity.Branch;
import com.hms.branch.repository.BranchRepository;
import com.hms.department.dto.DepartmentResponse;
import com.hms.department.entity.Department;
import com.hms.department.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final BranchRepository branchRepository;

    public DepartmentService(
            DepartmentRepository departmentRepository,
            BranchRepository branchRepository) {
        this.departmentRepository = departmentRepository;
        this.branchRepository = branchRepository;
    }

    private DepartmentResponse mapToResponse(Department department) {
        return new DepartmentResponse(
                department.getId(),
                department.getBranch().getId(),
                department.getBranch().getName(),
                department.getName(),
                department.getCode(),
                department.getDescription(),
                department.getActive(),
                department.getCreatedAt()
        );
    }

    @Transactional(readOnly = true)
    public List<DepartmentResponse> getAllDepartments() {
        return departmentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public DepartmentResponse getDepartmentById(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Department not found with ID: " + id));

        return mapToResponse(department);
    }

    @Transactional(readOnly = true)
    public List<DepartmentResponse> getDepartmentsByBranch(
            Long branchId) {

        if (!branchRepository.existsById(branchId)) {
            throw new RuntimeException(
                    "Branch not found with ID: " + branchId);
        }

        return departmentRepository.findByBranchId(branchId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public DepartmentResponse createDepartment(
            Long branchId, Department department) {

        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Branch not found with ID: " + branchId));

        if (departmentRepository.existsByCode(department.getCode())) {
            throw new RuntimeException(
                    "Department code already exists");
        }

        department.setBranch(branch);

        Department savedDepartment =
                departmentRepository.save(department);

        return mapToResponse(savedDepartment);
    }

    public DepartmentResponse updateDepartment(
            Long id, Department updatedDepartment) {

        Department existingDepartment =
                departmentRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Department not found with ID: " + id));

        departmentRepository.findByCode(updatedDepartment.getCode())
                .filter(department ->
                        !department.getId().equals(id))
                .ifPresent(department -> {
                    throw new RuntimeException(
                            "Department code already exists");
                });

        existingDepartment.setName(updatedDepartment.getName());
        existingDepartment.setCode(updatedDepartment.getCode());
        existingDepartment.setDescription(
                updatedDepartment.getDescription());
        existingDepartment.setActive(updatedDepartment.getActive());

        Department savedDepartment =
                departmentRepository.save(existingDepartment);

        return mapToResponse(savedDepartment);
    }

    public DepartmentResponse deactivateDepartment(Long id) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Department not found with ID: " + id));

        department.setActive(false);

        Department savedDepartment =
                departmentRepository.save(department);

        return mapToResponse(savedDepartment);
    }
}