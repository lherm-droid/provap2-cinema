package br.edu.fiec.provap2_cinema.service;

import br.edu.fiec.provap2_cinema.model.dto.SalaDTO;
import br.edu.fiec.provap2_cinema.model.entity.SalaEntity;
import br.edu.fiec.provap2_cinema.repository.SalaRepository;
import br.edu.fiec.provap2_cinema.repository.SessaoRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@AllArgsConstructor
public class SalaService {

    private final SalaRepository salaRepository;
    private final SessaoRepository sessaoRepository;

    public SalaEntity createSala(SalaDTO salaDTO) {
        salaDTO.validar();
        return salaRepository.save(new SalaEntity(salaDTO));
    }

    public List<SalaEntity> getAllSalas() {
        return salaRepository.findAll();
    }

    public SalaEntity getSalaById(Integer id) {
        return salaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sala não encontrada"));
    }

    public SalaEntity updateSalaById(Integer id, SalaDTO salaDTO) {
        salaDTO.validar();
        SalaEntity salaEntity = getSalaById(id);
        salaEntity.atualizarCom(salaDTO);
        return salaRepository.save(salaEntity);
    }

    public void deleteSalaById(Integer id) {
        SalaEntity salaEntity = getSalaById(id);

        if (sessaoRepository.existsBySalaId(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Sala possui sessões cadastradas");
        }

        salaRepository.delete(salaEntity);
    }
}