package edu.miu.cs.cs489.lesson9.adswebapp.dto;

public record AddressResponse(
    Integer addressId,
    String street,
    String city,
    String state,
    String zipCode
) {}
