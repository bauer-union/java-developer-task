package com.union.interview.controllers;

import com.union.interview.dtos.UpdateProviderStatusRequest;
import com.union.interview.services.ProviderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/providers")
@RequiredArgsConstructor
public class ProviderController {
    private final ProviderService service;

    @PutMapping("/{ico}/status")
    public ResponseEntity<Void> updateStatus(@PathVariable String ico,
                                             @Valid @RequestBody UpdateProviderStatusRequest req) {
        service.updateStatus(ico, req);
        return ResponseEntity.noContent().build();
    }
}