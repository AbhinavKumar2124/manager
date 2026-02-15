package com.adon.hospitalManagement;

import com.adon.hospitalManagement.entity.Insurance;
import com.adon.hospitalManagement.entity.Patient;
import com.adon.hospitalManagement.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class InsuranceTests {

    @Autowired
    private InsuranceService insuranceService;

    @Test
    public void testInsurance(){
        Insurance insurance = Insurance.builder()
                .policyNumber("HDFC_1234")
                .provider("HDFC")
                .validUntil(LocalDate.of(2030, 12, 12))
                .build();

        Patient patient = insuranceService.assignInsuranceToPatient(insurance, 1L);
        System.out.println(patient);

        Patient patientWithoutInsurance = insuranceService.disassociatePatientFromInsurance(patient.getId());
        System.out.println(patientWithoutInsurance);
    }
}
