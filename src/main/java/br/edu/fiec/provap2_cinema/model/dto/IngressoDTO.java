package br.edu.fiec.provap2_cinema.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IngressoDTO {

    private String nome;

    private Integer sessaoId;

    private BigDecimal preco;

    public void validar() {
        if (nome == null || nome.isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "nome é obrigatório");
        if (sessaoId == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "sessaoId é obrigatório");
        if (preco == null || preco.compareTo(BigDecimal.ZERO) < 0)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "preco deve ser maior ou igual a 0");
    }
}