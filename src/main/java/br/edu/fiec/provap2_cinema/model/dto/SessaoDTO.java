package br.edu.fiec.provap2_cinema.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SessaoDTO {

    private Integer filmeId;

    private Integer salaId;

    private String horario; // 17:00 - 18:50

    public void validar() {
        if (filmeId == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "filmeId é obrigatório");
        if (salaId == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "salaId é obrigatório");
        if (horario == null || horario.isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "horario é obrigatório");
    }
}