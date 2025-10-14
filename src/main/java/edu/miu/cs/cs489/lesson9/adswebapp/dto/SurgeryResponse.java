package edu.miu.cs.cs489.lesson9.adswebapp.dto;

public record SurgeryResponse(
    Integer surgeryId,
    String surgeryNumber,
    String surgeryName,
    AddressResponse address
) {}
