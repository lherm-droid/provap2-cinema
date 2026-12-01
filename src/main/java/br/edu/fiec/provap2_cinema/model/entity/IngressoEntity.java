package br.edu.fiec.provap2_cinema.model.entity;

import br.edu.fiec.provap2_cinema.model.dto.IngressoDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IngressoEntity {

    private Integer id;

    private String nome;

    private Integer sessaoId;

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