
package com.hms.branch.repository;

import com.hms.branch.entity.Branch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BranchRepository extends JpaRepository<Branch, Long> {

    List<Branch> findByHospitalId(Long hospitalId);

    Optional<Branch> findByCode(String code);

    boolean existsByCode(String code);

    boolean existsByCodeAndHospitalId(String code, Long hospitalId);
}
