package com.example.ExampleFlyway.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    @Query("""
           select r from Reserva r
           where r.equipamento.id = :equipamentoId
            and r.periodo.retirada < :fim
            and r.periodo.entrega > :inicio 
            """)
    List<Reserva> conflitos(Long equipamentoId, LocalDateTime inicio, LocalDateTime fim);
}
