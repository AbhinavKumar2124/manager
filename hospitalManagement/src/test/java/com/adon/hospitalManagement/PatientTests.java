package com.adon.hospitalManagement;

import com.adon.hospitalManagement.entity.Patient;
import com.adon.hospitalManagement.repository.PatientRepository;
import com.adon.hospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository(){
        List<Patient> patientList = patientRepository.findAll();
        System.out.println(patientList);

//        Patient p1 = new Patient();
//        patientRepository.save(p1);
    }

    @Test
    public void testTransactions() {
//        Patient patient = patientService.getPatientById(1L);
//
//        System.out.println(patient);

//        List<Patient> patientList = patientRepository.findByName("Kabir Singh");
//        List<Patient> patientList = patientRepository.findByBirthDateOrEmail(LocalDate.of(1988, 03, 15), "kabir.singh@example.com");

        List<Patient> patientList = patientRepository.findByNameContaining("Kabir");
        for (Patient patient : patientList) {
            System.out.println(patient);
        }
    }
}
