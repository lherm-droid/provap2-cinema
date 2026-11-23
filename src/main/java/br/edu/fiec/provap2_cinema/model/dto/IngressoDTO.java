package br.edu.fiec.provap2_cinema.model.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IngressoDTO {

    @NotBlank
    private String nome;

    @NotNull
    private Integer sessaoId;

    @NotNull
    @DecimalMin("0.00")
    private BigDecimal preco;
}
