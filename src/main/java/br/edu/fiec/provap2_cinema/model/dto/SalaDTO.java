package br.edu.fiec.provap2_cinema.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalaDTO {

    private String nome; // Ex.: Sala 01

    private String categoria; // Econômica | Vip

    private Integer capacidade; // Ex.: 150

    private Boolean disponivel; // Ex.: False (Manutenção)

    public void validar() {
        if (nome == null || nome.isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "nome é obrigatório");
        if (capacidade == null || capacidade <= 0)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "capacidade deve ser positiva");
        if (disponivel == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "disponivel é obrigatório");
    }
}