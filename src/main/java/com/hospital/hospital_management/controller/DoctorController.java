package com.hospital.hospital_management.controller;

import com.hospital.hospital_management.dto.ApiResponse;
import com.hospital.hospital_management.model.Doctor;
import com.hospital.hospital_management.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    // GET all doctors
    @GetMapping
    public ResponseEntity<ApiResponse<List<Doctor>>> getAllDoctors() {
        List<Doctor> doctors = doctorService.getAllDoctors();
        return ResponseEntity.ok(new ApiResponse<>(200, "Doctors fetched successfully!", doctors));
    }

 // GET doctor by ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Doctor>> getDoctorById(@PathVariable Integer id) {
        Doctor doctor = doctorService.getDoctorById(id);
        return ResponseEntity.ok(new ApiResponse<>(200, "Doctor fetched successfully!", doctor));
    }

    // POST - add doctor
    @PostMapping
    public ResponseEntity<ApiResponse<Doctor>> addDoctor(@Valid @RequestBody Doctor doctor) {
        Doctor saved = doctorService.addDoctor(doctor);
        return ResponseEntity.ok(new ApiResponse<>(201, "Doctor created successfully!", saved));
    }

    // PUT - update doctor
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Doctor>> updateDoctor(@PathVariable Integer id,
                                                             @Valid @RequestBody Doctor doctor) {
        Doctor updated = doctorService.updateDoctor(id, doctor);
        return ResponseEntity.ok(new ApiResponse<>(200, "Doctor updated successfully!", updated));
    }

    // DELETE - remove doctor
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteDoctor(@PathVariable Integer id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.ok(new ApiResponse<>(200, "Doctor deleted successfully!", null));
    }
}