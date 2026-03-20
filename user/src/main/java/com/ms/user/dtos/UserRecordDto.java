package com.ms.user.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

public record UserRecordDto(@NotBlank String name, @NotBlank @Valid String email) { }