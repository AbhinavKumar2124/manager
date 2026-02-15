package com.adon.hospitalManagement.service;

import com.adon.hospitalManagement.entity.Appointment;
import com.adon.hospitalManagement.entity.Doctor;
import com.adon.hospitalManagement.entity.Patient;
import com.adon.hospitalManagement.repository.AppointmentRepository;
import com.adon.hospitalManagement.repository.DoctorRepository;
import com.adon.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Appointment createAppointment(Appointment appointment, Long doctorId, Long patientId){
        Doctor doctor = doctorRepository.findById(patientId).orElseThrow();
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        if(appointment.getId() != null) throw new IllegalArgumentException("Appointment is already created");

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        patient.getAppointments().add(appointment); //to maintain bidirectional consistency

        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment reassignAppoinmentToAnotherDoctor(Long appointmentId, Long doctorId){
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setDoctor(doctor); //this will automatically call the update, because it is dirty now.

        doctor.getAppointments().add(appointment); //to maintain bidirectional consistency

        return appointment;
    }
}
