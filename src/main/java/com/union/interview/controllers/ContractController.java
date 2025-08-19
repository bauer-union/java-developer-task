package com.union.interview.controllers;

import com.union.interview.dtos.ContractResponse;
import com.union.interview.dtos.CreateContractRequest;
import com.union.interview.services.ContractService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/contracts")
@RequiredArgsConstructor
public class ContractController {
    private final ContractService service;

    @PostMapping
    public ResponseEntity<ContractResponse> create(@Valid @RequestBody CreateContractRequest req) {
        var created = service.create(req);
        return ResponseEntity.created(URI.create("/contracts/" + created.id())).body(created);
    }

    @GetMapping("/{id}")
    public ContractResponse get(@PathVariable Long id) {
        return service.get(id);
    }
}