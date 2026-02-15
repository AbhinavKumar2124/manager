package com.adon.hospitalManagement;

import com.adon.hospitalManagement.entity.Appointment;
import com.adon.hospitalManagement.service.AppointmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest
public class AppointmentTests {

    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void testCreateAppointment(){
        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2026, 2, 1, 14, 0, 0))
                .reason("headeche")
                .build();

        Appointment newAppointment = appointmentService.createAppointment(appointment, 1L, 1L);

        System.out.println(newAppointment);

        Appointment reassignedAppointment = appointmentService.reassignAppoinmentToAnotherDoctor(newAppointment.getId(), 3L);

        System.out.println(reassignedAppointment);
    }



}
