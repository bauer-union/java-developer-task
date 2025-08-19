package com.union.interview.dtos;

import com.union.interview.entity.Status;

import java.math.BigDecimal;

public record ContractResponse(
        Long id,
        String providerIco,
        String providerName,
        String serviceCode,
        String serviceName,
        Integer quantity,
        BigDecimal totalPrice,
        Status status
) {
}
