package com.hospital.hospital_management.service;

import com.hospital.hospital_management.model.Patient;
import com.hospital.hospital_management.model.Doctor;
import com.hospital.hospital_management.model.Appointment;
import com.hospital.hospital_management.exception.ResourceNotFoundException;
import com.hospital.hospital_management.repository.PatientRepository;
import com.hospital.hospital_management.repository.AppointmentRepository;
import com.hospital.hospital_management.repository.DoctorRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {
    private static final Logger logger = LoggerFactory.getLogger(AppointmentService.class);

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    public AppointmentService(AppointmentRepository appointmentRepository,
            PatientRepository patientRepository,
            DoctorRepository doctorRepository) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
    }

    // GET all appointments
    public List<Appointment> getAllAppointments() {
        logger.info("Fetching all appointments");
        return appointmentRepository.findAll();
    }

    // GET appointment by ID
    public Appointment getAppointmentById(Integer id) {
        logger.info("Fetching appointment with id: {}", id);
        return appointmentRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Appointment with id {} not found!", id);
                    return new ResourceNotFoundException("Appointment", id);
                });
    }

    // GET appointments by doctor
    public List<Appointment> getAppointmentsByDoctor(Integer doctorId) {
        logger.info("Fetching appointments for doctor id: {}", doctorId);
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor", doctorId));
        return appointmentRepository.findByDoctor(doctor);
    }

    // GET appointments by patient
    public List<Appointment> getAppointmentsByPatient(Integer patientId) {
        logger.info("Fetching appointments for patient id: {}", patientId);
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient", patientId));
        return appointmentRepository.findByPatient(patient);
    }

    // post -BOOK APPOINTMENT
    public Appointment bookAppointment(Appointment appointment) {
        logger.info("Booking new appointment");

        // fetch full patient
        Patient patient = patientRepository.findById(appointment.getPatient().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient", appointment.getPatient().getId()));

        // Fetch full doctor
        Doctor doctor = doctorRepository.findById(appointment.getDoctor().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor", appointment.getDoctor().getId()));

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setStatus("PENDING");

        return appointmentRepository.save(appointment);

    }

    // PUT - update appointment status
    public Appointment updateAppointment(Integer id, Appointment updatedAppointment) {
        logger.info("Updating appointment with id: {}", id);
        Appointment appointment = getAppointmentById(id);
        appointment.setStatus(updatedAppointment.getStatus());
        appointment.setNotes(updatedAppointment.getNotes());
        appointment.setAppointmentDate(updatedAppointment.getAppointmentDate());
        return appointmentRepository.save(appointment);
    }

    // DELETE - cancel appointment
    public boolean deleteAppointment(Integer id) {
        logger.info("Deleting appointment with id: {}", id);
        if (appointmentRepository.existsById(id)) {
            appointmentRepository.deleteById(id);
            logger.info("Appointment deleted successfully with id: {}", id);
            return true;
        }
        logger.warn("Appointment with id {} not found for deletion!", id);
        return false;
    }

}