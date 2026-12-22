
package com.hms.branch.service;

import com.hms.branch.dto.BranchResponse;
import com.hms.branch.entity.Branch;
import com.hms.branch.repository.BranchRepository;
import com.hms.hospital.entity.Hospital;
import com.hms.hospital.repository.HospitalRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BranchService {

    private final BranchRepository branchRepository;
    private final HospitalRepository hospitalRepository;

    public BranchService(
            BranchRepository branchRepository,
            HospitalRepository hospitalRepository) {
        this.branchRepository = branchRepository;
        this.hospitalRepository = hospitalRepository;
    }

    private BranchResponse mapToResponse(Branch branch) {
        return new BranchResponse(
                branch.getId(),
                branch.getHospital().getId(),
                branch.getHospital().getName(),
                branch.getName(),
                branch.getCode(),
                branch.getAddress(),
                branch.getPhone(),
                branch.getActive(),
                branch.getCreatedAt()
        );
    }

    @Transactional(readOnly = true)
    public List<BranchResponse> getAllBranches() {
        return branchRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public BranchResponse getBranchById(Long id) {
        return mapToResponse(
                branchRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Branch not found with ID: " + id))
        );
    }

    @Transactional(readOnly = true)
    public List<BranchResponse> getBranchesByHospital(Long hospitalId) {

        if (!hospitalRepository.existsById(hospitalId)) {
            throw new RuntimeException(
                    "Hospital not found with ID: " + hospitalId);
        }

        return branchRepository.findByHospitalId(hospitalId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public BranchResponse createBranch(Long hospitalId, Branch branch) {

        Hospital hospital = hospitalRepository.findById(hospitalId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Hospital not found with ID: " + hospitalId));

        if (branchRepository.existsByCode(branch.getCode())) {
            throw new RuntimeException("Branch code already exists");
        }

        branch.setHospital(hospital);

        Branch savedBranch = branchRepository.save(branch);

        return mapToResponse(savedBranch);
    }

    public BranchResponse updateBranch(Long id, Branch updatedBranch) {

        Branch existingBranch = branchRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Branch not found with ID: " + id));

        branchRepository.findByCode(updatedBranch.getCode())
                .filter(branch -> !branch.getId().equals(id))
                .ifPresent(branch -> {
                    throw new RuntimeException(
                            "Branch code already exists");
                });

        existingBranch.setName(updatedBranch.getName());
        existingBranch.setCode(updatedBranch.getCode());
        existingBranch.setAddress(updatedBranch.getAddress());
        existingBranch.setPhone(updatedBranch.getPhone());
        existingBranch.setActive(updatedBranch.getActive());

        Branch savedBranch = branchRepository.save(existingBranch);

        return mapToResponse(savedBranch);
    }

    public BranchResponse deactivateBranch(Long id) {

        Branch branch = branchRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Branch not found with ID: " + id));

        branch.setActive(false);

        Branch savedBranch = branchRepository.save(branch);

        return mapToResponse(savedBranch);
    }
}
