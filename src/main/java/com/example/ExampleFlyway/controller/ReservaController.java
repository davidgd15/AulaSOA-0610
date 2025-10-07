package com.example.ExampleFlyway.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reservas")

public class ReservaController {
    private final ReservaService service;
    public ReservaController(ReservaService service) {this.service = service;}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservaResponseDTO criar(@RequestBody @Valid ReservaResquestDTO dto) {
        return service.reservar(dto);
    }
}
