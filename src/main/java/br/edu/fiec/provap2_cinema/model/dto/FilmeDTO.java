package br.edu.fiec.provap2_cinema.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FilmeDTO {

    private String titulo;

    private String genero;

    private Integer duracaoEmMinutos;

    private String classificacao;

    public void validar() {
        if (titulo == null || titulo.isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "titulo é obrigatório");
        if (genero == null || genero.isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "genero é obrigatório");
        if (duracaoEmMinutos == null || duracaoEmMinutos <= 0)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "duracaoEmMinutos deve ser positivo");
        if (classificacao == null || classificacao.isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "classificacao é obrigatória");
    }
}