package com.union.interview.services;

import com.union.interview.dtos.ContractResponse;
import com.union.interview.dtos.CreateContractRequest;
import com.union.interview.entity.Contract;
import com.union.interview.entity.Provider;
import com.union.interview.entity.ServiceOffering;
import com.union.interview.entity.Status;
import com.union.interview.exceptions.BadRequestException;
import com.union.interview.exceptions.NotFoundException;
import com.union.interview.repository.ContractRepository;
import com.union.interview.repository.ProviderRepository;
import com.union.interview.repository.ServiceOfferingRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ContractService {
    private final ProviderRepository providerRepo;
    private final ServiceOfferingRepository serviceRepo;
    private final ContractRepository contractRepo;

    @Transactional
    public ContractResponse create(CreateContractRequest req) {
        Provider provider = providerRepo.findByIco(req.providerIco())
                .orElseThrow(() -> new NotFoundException("Provider not found: " + req.providerIco()));
        ServiceOffering service = serviceRepo.findByCode(req.serviceCode())
                .orElseThrow(() -> new NotFoundException("Service not found: " + req.serviceCode()));

        if (provider.getStatus() == Status.TERMINATED) {
            throw new BadRequestException("Cannot create contract for terminated provider");
        }

        BigDecimal total = service.getUnitPrice().multiply(BigDecimal.valueOf(req.quantity()));

        Contract c = Contract.builder()
                .provider(provider)
                .service(service)
                .quantity(req.quantity())
                .totalPrice(total)
                .status(Status.ACTIVE)
                .build();

        Contract saved = contractRepo.save(c);
        return toDto(saved);
    }

    @Transactional
    public ContractResponse get(Long id) {
        Contract c = contractRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Contract not found: " + id));
        return toDto(c);
    }

    private ContractResponse toDto(Contract c) {
        return new ContractResponse(
                c.getId(),
                c.getProvider().getIco(),
                c.getProvider().getName(),
                c.getService().getCode(),
                c.getService().getName(),
                c.getQuantity(),
                c.getTotalPrice(),
                c.getStatus()
        );
    }
}