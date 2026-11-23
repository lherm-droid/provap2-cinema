package br.edu.fiec.provap2_cinema.model.entity;

import br.edu.fiec.provap2_cinema.model.dto.SalaDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "sala")
public class SalaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer salaId;

    @Column(nullable = false)
    private String nome;

    private String categoria;

    @Column(nullable = false)
    private Integer capacidade;

    @Column(nullable = false)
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
