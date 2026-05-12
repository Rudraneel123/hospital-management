package com.hospital.hospital_management.service;

import com.hospital.hospital_management.model.Patient;
import com.hospital.hospital_management.exception.ResourceNotFoundException;
import com.hospital.hospital_management.repository.PatientRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private static final Logger logger = LoggerFactory.getLogger(PatientService.class);

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    // GET all patients
    public List<Patient> getAllPatients() {
        logger.info("Fetching all patients");
        return patientRepository.findAll();
    }

    // GET patient by ID
    public Patient getPatientById(Integer id) {
        logger.info("Fetching patient with id: {}", id);
        return patientRepository.findById(id).orElseThrow(() -> {
                    logger.error("Patient with id {} not found!", id);
                    return new ResourceNotFoundException("Patient", id);
                });
    }

    // POST - add patient
    public Patient addPatient(Patient patient) {
        logger.info("Adding new patient: {}", patient.getName());
        return patientRepository.save(patient);
    }

    // PUT - update patient
    public Patient updatePatient(Integer id, Patient updatedPatient) {
        logger.info("Updating patient with id: {}", id);
        Patient patient = getPatientById(id);
        patient.setName(updatedPatient.getName());
        patient.setAge(updatedPatient.getAge());
        patient.setGender(updatedPatient.getGender());
        patient.setPhone(updatedPatient.getPhone());
        patient.setAddress(updatedPatient.getAddress());
        return patientRepository.save(patient);
    }

    // DELETE - remove patient
    public boolean deletePatient(Integer id) {
        logger.info("Deleting patient with id: {}", id);
        if (patientRepository.existsById(id)) {
            patientRepository.deleteById(id);
            logger.info("Patient deleted successfully with id: {}", id);
            return true;
        }
        logger.warn("Patient with id {} not found for deletion!", id);
        return false;
    }

}
