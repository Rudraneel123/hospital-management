package com.hospital.hospital_management.repository;

import com.hospital.hospital_management.model.MedicalRecord;
import com.hospital.hospital_management.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord,Integer> {
    List<MedicalRecord> findByPatient(Patient patient);
}
