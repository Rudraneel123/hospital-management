package com.hospital.hospital_management.service;

import com.hospital.hospital_management.model.Patient;
import com.hospital.hospital_management.model.Doctor;
import com.hospital.hospital_management.model.MedicalRecord;
import com.hospital.hospital_management.exception.ResourceNotFoundException;
import com.hospital.hospital_management.repository.PatientRepository;
import com.hospital.hospital_management.repository.MedicalRecordRepository;
import com.hospital.hospital_management.repository.DoctorRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicalRecordService {

    private static final Logger logger = LoggerFactory.getLogger(MedicalRecordService.class);

    private final MedicalRecordRepository medicalRecordRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    public MedicalRecordService(MedicalRecordRepository medicalRecordRepository,
                                PatientRepository patientRepository,
                                DoctorRepository doctorRepository) {
        this.medicalRecordRepository = medicalRecordRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
    }

    // GET all records
    public List<MedicalRecord> getAllRecords() {
        logger.info("Fetching all medical records");
        return medicalRecordRepository.findAll();
    }

    // GET record by ID
    public MedicalRecord getRecordById(Integer id) {
        logger.info("Fetching medical record with id: {}", id);
        return medicalRecordRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Medical record with id {} not found!", id);
                    return new ResourceNotFoundException("MedicalRecord", id);
                });
    }

    // GET records by patient
    public List<MedicalRecord> getRecordsByPatient(Integer patientId) {
        logger.info("Fetching medical records for patient id: {}", patientId);
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient", patientId));
        return medicalRecordRepository.findByPatient(patient);
    }

    // POST - add medical record
    public MedicalRecord addRecord(MedicalRecord record) {
        logger.info("Adding new medical record");

        // Fetch full patient
        Patient patient = patientRepository.findById(record.getPatient().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient", record.getPatient().getId()));

        // Fetch full doctor
        Doctor doctor = doctorRepository.findById(record.getDoctor().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor", record.getDoctor().getId()));

        record.setPatient(patient);
        record.setDoctor(doctor);

        return medicalRecordRepository.save(record);
    }

    // DELETE - remove record
    public boolean deleteRecord(Integer id) {
        logger.info("Deleting medical record with id: {}", id);
        if (medicalRecordRepository.existsById(id)) {
            medicalRecordRepository.deleteById(id);
            logger.info("Medical record deleted successfully with id: {}", id);
            return true;
        }
        logger.warn("Medical record with id {} not found for deletion!", id);
        return false;
    }
}

