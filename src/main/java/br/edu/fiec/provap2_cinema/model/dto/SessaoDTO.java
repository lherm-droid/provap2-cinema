package br.edu.fiec.provap2_cinema.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SessaoDTO {

    @NotNull
    private Integer filmeId;

    @NotNull
    private Integer salaId;

    @NotBlank
    private String horario; // 17:00 - 18:50
}
