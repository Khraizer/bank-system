package com.khraizer.PegasusBank.user.application.dto;

public record UserRequestDto(String userId, String firstName, String lastName, String email, String role, String password) {
}
