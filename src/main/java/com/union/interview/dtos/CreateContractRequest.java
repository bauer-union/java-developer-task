package com.union.interview.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record CreateContractRequest(
        @NotBlank @Pattern(regexp = "\\d{8}", message = "ICO must be exactly 8 digits") String providerIco,
        @NotBlank String serviceCode,
        @NotNull @Min(1) Integer quantity
) {
}