package com.example.ExampleFlyway.domain.vo;

import jakarta.persistence.Embeddable;

import java.time.LocalDateTime;

@Embeddable
public class PeriodoReserva {
    private LocalDateTime retirada;
    private LocalDateTime entrega;
}
