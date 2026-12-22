
package com.hms.hospital.service;

import com.hms.hospital.entity.Hospital;
import com.hms.hospital.repository.HospitalRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class HospitalService {

    private final HospitalRepository hospitalRepository;

    public HospitalService(HospitalRepository hospitalRepository) {
        this.hospitalRepository = hospitalRepository;
    }

    // Get all hospitals
    @Transactional(readOnly = true)
    public List<Hospital> getAllHospitals() {
        return hospitalRepository.findAll();
    }

    // Get hospital by ID
    @Transactional(readOnly = true)
    public Hospital getHospitalById(Long id) {
        return hospitalRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Hospital not found with ID: " + id));
    }

    // Create hospital
    public Hospital createHospital(Hospital hospital) {

        if (hospitalRepository.existsByCode(hospital.getCode())) {
            throw new RuntimeException("Hospital code already exists");
        }

        return hospitalRepository.save(hospital);
    }

    // Update hospital
    public Hospital updateHospital(Long id, Hospital updatedHospital) {

        Hospital existingHospital = getHospitalById(id);

        hospitalRepository.findByCode(updatedHospital.getCode())
                .filter(h -> !h.getId().equals(id))
                .ifPresent(h -> {
                    throw new RuntimeException("Hospital code already exists");
                });

        existingHospital.setName(updatedHospital.getName());
        existingHospital.setCode(updatedHospital.getCode());
        existingHospital.setAddress(updatedHospital.getAddress());
        existingHospital.setPhone(updatedHospital.getPhone());
        existingHospital.setEmail(updatedHospital.getEmail());
        existingHospital.setActive(updatedHospital.getActive());

        return hospitalRepository.save(existingHospital);
    }

    // Deactivate hospital
    public Hospital deactivateHospital(Long id) {

        Hospital hospital = getHospitalById(id);
        hospital.setActive(false);

        return hospitalRepository.save(hospital);
    }
}
