package com.union.interview.services;

import com.union.interview.dtos.UpdateProviderStatusRequest;
import com.union.interview.entity.Provider;
import com.union.interview.entity.Status;
import com.union.interview.exceptions.NotFoundException;
import com.union.interview.repository.ContractRepository;
import com.union.interview.repository.ProviderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProviderService {
    private final ProviderRepository providerRepo;
    private final ContractRepository contractRepo;

    @Transactional
    public void updateStatus(String ico, UpdateProviderStatusRequest req) {
        Provider p = providerRepo.findByIco(ico)
                .orElseThrow(() -> new NotFoundException("Provider not found: " + ico));

        Status newStatus = req.status();
        p.setStatus(newStatus);

        contractRepo.findAll().stream()
                .filter(c -> c.getProvider().getId().equals(p.getId()))
                .forEach(c -> c.setStatus(newStatus));
    }
}