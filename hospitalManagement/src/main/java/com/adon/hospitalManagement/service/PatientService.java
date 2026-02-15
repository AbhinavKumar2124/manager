package com.adon.hospitalManagement.service;

import com.adon.hospitalManagement.entity.Patient;
import com.adon.hospitalManagement.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

//    public Patient getPatientById(Long id){
//        Patient p = patientRepository.findById(id).orElseThrow();
//
//        p.setName("dzfghbdf");
//        return p;
//    }


}
