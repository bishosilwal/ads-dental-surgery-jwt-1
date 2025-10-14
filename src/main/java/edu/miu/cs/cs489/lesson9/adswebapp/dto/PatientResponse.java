package edu.miu.cs.cs489.lesson9.adswebapp.dto;

import java.time.LocalDate;

public record PatientResponse(
    Integer patientId,
    String patientNumber,
    String firstName,
    String lastName,
    String phoneNumber,
    String email,
    LocalDate dateOfBirth,
    AddressResponse primaryAddress
) {}
