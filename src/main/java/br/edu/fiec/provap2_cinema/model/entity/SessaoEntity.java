package br.edu.fiec.provap2_cinema.model.entity;

import br.edu.fiec.provap2_cinema.model.dto.SessaoDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SessaoEntity {

    private Integer sessaoId;

    private Integer filmeId;

    private Integer salaId;

    private String horario;

    public SessaoEntity(SessaoDTO sessaoDTO) {
        atualizarCom(sessaoDTO);
    }

    public void atualizarCom(SessaoDTO sessaoDTO) {
        setFilmeId(sessaoDTO.getFilmeId());
        setSalaId(sessaoDTO.getSalaId());
        setHorario(sessaoDTO.getHorario());
    }
}