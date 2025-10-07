package com.example.ExampleFlyway.service;

import com.example.ExampleFlyway.dto.ReservaRequestDTO;
import com.example.ExampleFlyway.dto.ReservaResponseDTO;
import com.example.ExampleFlyway.repository.ReservaRepository;

public class ReservaService {
    private final ReservaRepository reservas;

    public ReservaService(ReservaRepository reservas) {this.reservas = reservas;}

    public ReservaResponseDTO reservar(ReservaRequestDTO dto){
        var conflitos = reservas.conflitos(dto.equipamentoId(),dto.retirada(),dto.entrega());
        if(!conflitos.isEmpty())
            throw new IllegalStateException("Equipamento indisponivel");

        //...criação
    }
}
