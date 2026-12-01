package br.edu.fiec.provap2_cinema.service;

import br.edu.fiec.provap2_cinema.model.dto.FilmeDTO;
import br.edu.fiec.provap2_cinema.model.entity.FilmeEntity;
import br.edu.fiec.provap2_cinema.repository.FilmeRepository;
import br.edu.fiec.provap2_cinema.repository.SessaoRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@AllArgsConstructor
public class FilmeService {

    private final FilmeRepository filmeRepository;
    private final SessaoRepository sessaoRepository;

    public FilmeEntity createFilme(FilmeDTO filmeDTO) {
        filmeDTO.validar();
        return filmeRepository.save(new FilmeEntity(filmeDTO));
    }

    public List<FilmeEntity> getAllFilmes() {
        return filmeRepository.findAll();
    }

    public FilmeEntity getFilmeById(Integer id) {
        return filmeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Filme não encontrado"));
    }

    public List<FilmeEntity> findAllByTitulo(String titulo) {
        return filmeRepository.findAllByTituloContainingIgnoreCase(titulo);
    }

    public List<FilmeEntity> findAllByGenero(String genero) {
        return filmeRepository.findAllByGeneroIgnoreCase(genero);
    }

    public FilmeEntity updateFilmeById(Integer id, FilmeDTO filmeDTO) {
        filmeDTO.validar();
        FilmeEntity filmeEntity = getFilmeById(id);
        filmeEntity.atualizarCom(filmeDTO);
        return filmeRepository.save(filmeEntity);
    }

    public void deleteFilmeById(Integer id) {
        FilmeEntity filmeEntity = getFilmeById(id);

        if (sessaoRepository.existsByFilmeId(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Filme possui sessões cadastradas");
        }

        filmeRepository.delete(filmeEntity);
    }
}