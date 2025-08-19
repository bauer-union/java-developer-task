package com.union.interview.dtos;

import com.union.interview.entity.Status;
import jakarta.validation.constraints.NotNull;

public record UpdateProviderStatusRequest(@NotNull Status status) {
}