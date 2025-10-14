package edu.miu.cs.cs489.lesson9.adswebapp.dto;

public record DentistResponse(
    Integer dentistId,
    String dentistNumber,
    String firstName,
    String lastName,
    String phoneNumber,
    String email,
    AddressResponse address
) {}
