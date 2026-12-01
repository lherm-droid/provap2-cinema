package br.edu.fiec.provap2_cinema.model.entity;

import br.edu.fiec.provap2_cinema.model.dto.SalaDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalaEntity {

    private Integer salaId;

    private String nome;

    private String categoria;

    private Integer capacidade;

    private Boolean disponivel;

    public SalaEntity(SalaDTO salaDTO) {
        atualizarCom(salaDTO);
    }

    public void atualizarCom(SalaDTO salaDTO) {
        setNome(salaDTO.getNome());
        setCategoria(salaDTO.getCategoria());
        setCapacidade(salaDTO.getCapacidade());
        setDisponivel(salaDTO.getDisponivel());
    }
}