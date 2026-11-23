package br.edu.fiec.provap2_cinema.model.entity;

import br.edu.fiec.provap2_cinema.model.dto.SessaoDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "sessao")
public class SessaoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer sessaoId;

    @Column(nullable = false)
    private Integer filmeId;

    @Column(nullable = false)
    private Integer salaId;

    @Column(nullable = false)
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
