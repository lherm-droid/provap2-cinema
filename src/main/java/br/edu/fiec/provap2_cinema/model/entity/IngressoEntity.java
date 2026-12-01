package br.edu.fiec.provap2_cinema.model.entity;

import br.edu.fiec.provap2_cinema.model.dto.IngressoDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "ingresso")
public class IngressoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private Integer sessaoId;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;

    public IngressoEntity(IngressoDTO ingressoDTO) {
        atualizarCom(ingressoDTO);
    }

    public void atualizarCom(IngressoDTO ingressoDTO) {
        setNome(ingressoDTO.getNome());
        setSessaoId(ingressoDTO.getSessaoId());
        setPreco(ingressoDTO.getPreco());
    }
}
