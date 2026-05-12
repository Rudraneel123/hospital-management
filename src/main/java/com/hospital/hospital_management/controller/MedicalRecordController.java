package com.hospital.hospital_management.controller;

import com.hospital.hospital_management.dto.ApiResponse;
import com.hospital.hospital_management.model.MedicalRecord;
import com.hospital.hospital_management.service.MedicalRecordService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/records")
public class MedicalRecordController {

    private final MedicalRecordService medicalRecordService;

    public MedicalRecordController(MedicalRecordService medicalRecordService) {
        this.medicalRecordService = medicalRecordService;
    }

    // GET all records
    @GetMapping
    public ResponseEntity<ApiResponse<List<MedicalRecord>>> getAllRecords() {
        List<MedicalRecord> records = medicalRecordService.getAllRecords();
        return ResponseEntity.ok(new ApiResponse<>(200, "Records fetched successfully!", records));
    }

    // GET record by ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<MedicalRecord>> getRecordById(@PathVariable Integer id) {
        MedicalRecord record = medicalRecordService.getRecordById(id);
        return ResponseEntity.ok(new ApiResponse<>(200, "Record fetched successfully!", record));
    }

    // GET records by patient
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<ApiResponse<List<MedicalRecord>>> getRecordsByPatient(@PathVariable Integer patientId) {
        List<MedicalRecord> records = medicalRecordService.getRecordsByPatient(patientId);
        return ResponseEntity.ok(new ApiResponse<>(200, "Records fetched successfully!", records));
    }

    // POST - add record
    @PostMapping
    public ResponseEntity<ApiResponse<MedicalRecord>> addRecord(@Valid @RequestBody MedicalRecord record) {
        MedicalRecord saved = medicalRecordService.addRecord(record);
        return ResponseEntity.ok(new ApiResponse<>(201, "Record created successfully!", saved));
    }

    // DELETE - remove record
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteRecord(@PathVariable Integer id) {
        medicalRecordService.deleteRecord(id);
        return ResponseEntity.ok(new ApiResponse<>(200, "Record deleted successfully!", null));
    }
}