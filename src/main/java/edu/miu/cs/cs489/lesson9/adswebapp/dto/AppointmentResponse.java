package edu.miu.cs.cs489.lesson9.adswebapp.dto;

import java.time.LocalDateTime;

public record AppointmentResponse(
    Integer appointmentId,
    LocalDateTime appointmentDateTime,
    DentistResponse dentist,
    PatientResponse patient,
    SurgeryResponse surgery
) {}
