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
public class FilmeDTO {

    @NotBlank
    private String titulo;

    @NotBlank
    private String genero;

    @NotNull
    @Positive
    private Integer duracaoEmMinutos;

    @NotBlank
    private String classificacao;
}
