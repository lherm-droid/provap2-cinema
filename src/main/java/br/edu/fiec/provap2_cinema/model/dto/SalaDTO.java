package br.edu.fiec.provap2_cinema.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalaDTO {

    @NotBlank
    private String nome; // Ex.: Sala 01

    private String categoria; // Econômica | Vip

    @NotNull
    @Positive
    private Integer capacidade; // Ex.: 150

    @NotNull
    private Boolean disponivel; // Ex.: False (Manutenção)
}
