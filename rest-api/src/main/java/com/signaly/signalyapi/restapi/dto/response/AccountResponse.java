package com.signaly.signalyapi.restapi.dto.response;

public record AccountResponse(Long id, String fullName, String email, boolean active) {
}
