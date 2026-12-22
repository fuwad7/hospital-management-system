
package com.hms.hospital.controller;

import com.hms.hospital.entity.Hospital;
import com.hms.hospital.service.HospitalService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hospitals")
@CrossOrigin(origins = "http://localhost:4200")
public class HospitalController {

    private final HospitalService hospitalService;

    public HospitalController(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    // Get all hospitals
    @GetMapping
    public ResponseEntity<List<Hospital>> getAllHospitals() {
        return ResponseEntity.ok(
                hospitalService.getAllHospitals()
        );
    }

    // Get hospital by ID
    @GetMapping("/{id}")
    public ResponseEntity<Hospital> getHospitalById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                hospitalService.getHospitalById(id)
        );
    }

    // Create hospital
    @PostMapping
    public ResponseEntity<Hospital> createHospital(
            @RequestBody Hospital hospital) {

        Hospital savedHospital =
                hospitalService.createHospital(hospital);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedHospital);
    }

    // Update hospital
    @PutMapping("/{id}")
    public ResponseEntity<Hospital> updateHospital(
            @PathVariable Long id,
            @RequestBody Hospital hospital) {

        return ResponseEntity.ok(
                hospitalService.updateHospital(id, hospital)
        );
    }

    // Deactivate hospital
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<Hospital> deactivateHospital(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                hospitalService.deactivateHospital(id)
        );
    }
}
