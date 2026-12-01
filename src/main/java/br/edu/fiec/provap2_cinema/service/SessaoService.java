package br.edu.fiec.provap2_cinema.service;

import br.edu.fiec.provap2_cinema.model.dto.SessaoDTO;
import br.edu.fiec.provap2_cinema.model.entity.SalaEntity;
import br.edu.fiec.provap2_cinema.model.entity.SessaoEntity;
import br.edu.fiec.provap2_cinema.repository.FilmeRepository;
import br.edu.fiec.provap2_cinema.repository.IngressoRepository;
import br.edu.fiec.provap2_cinema.repository.SalaRepository;
import br.edu.fiec.provap2_cinema.repository.SessaoRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@AllArgsConstructor
public class SessaoService {

    private final SessaoRepository sessaoRepository;
    private final FilmeRepository filmeRepository;
    private final SalaRepository salaRepository;
    private final IngressoRepository ingressoRepository;

    public SessaoEntity createSessao(SessaoDTO sessaoDTO) {
        sessaoDTO.validar();
        validarFilmeESala(sessaoDTO);
        return sessaoRepository.save(new SessaoEntity(sessaoDTO));
    }

    public List<SessaoEntity> getAllSessoes() {
        return sessaoRepository.findAll();
    }

    public SessaoEntity getSessaoById(Integer id) {
        return sessaoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sessão não encontrada"));
    }

    public SessaoEntity updateSessaoById(Integer id, SessaoDTO sessaoDTO) {
        sessaoDTO.validar();
        SessaoEntity sessaoEntity = getSessaoById(id);
        validarFilmeESala(sessaoDTO);
        sessaoEntity.atualizarCom(sessaoDTO);
        return sessaoRepository.save(sessaoEntity);
    }

    public void deleteSessaoById(Integer id) {
        SessaoEntity sessaoEntity = getSessaoById(id);

        if (ingressoRepository.existsBySessaoId(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Sessão possui ingressos vendidos");
        }

        sessaoRepository.delete(sessaoEntity);
    }

    private void validarFilmeESala(SessaoDTO sessaoDTO) {
        if (!filmeRepository.existsById(sessaoDTO.getFilmeId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Filme não encontrado");
        }

        SalaEntity sala = salaRepository.findById(sessaoDTO.getSalaId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sala não encontrada"));

        if (!sala.getDisponivel()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Sala indisponível");
        }
    }
}