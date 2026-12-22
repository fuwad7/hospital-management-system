package com.hms.department.repository;

import com.hms.department.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DepartmentRepository
        extends JpaRepository<Department, Long> {

    List<Department> findByBranchId(Long branchId);

    Optional<Department> findByCode(String code);

    boolean existsByCode(String code);

    boolean existsByCodeAndBranchId(String code, Long branchId);
}