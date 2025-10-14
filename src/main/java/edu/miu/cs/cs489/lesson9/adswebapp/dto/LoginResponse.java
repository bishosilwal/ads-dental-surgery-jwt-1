package edu.miu.cs.cs489.lesson9.adswebapp.dto;

import edu.miu.cs.cs489.lesson9.adswebapp.model.Role;

public record LoginResponse(
    String token,
    String username,
    String email,
    Role role,
    String message
) {}
