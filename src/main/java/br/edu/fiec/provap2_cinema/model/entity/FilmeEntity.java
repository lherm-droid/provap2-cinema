package br.edu.fiec.provap2_cinema.model.entity;

import br.edu.fiec.provap2_cinema.model.dto.FilmeDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FilmeEntity {

    private Integer id;

    private String titulo;

    private String genero;

    private Integer duracaoEmMinutos;

    private String classificacao;

    public FilmeEntity(FilmeDTO filmeDTO) {
        atualizarCom(filmeDTO);
    }

    public void atualizarCom(FilmeDTO filmeDTO) {
        setTitulo(filmeDTO.getTitulo());
        setGenero(filmeDTO.getGenero());
        setDuracaoEmMinutos(filmeDTO.getDuracaoEmMinutos());
        setClassificacao(filmeDTO.getClassificacao());
    }
}