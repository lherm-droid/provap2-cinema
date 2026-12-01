package br.edu.fiec.provap2_cinema.service;

import br.edu.fiec.provap2_cinema.model.dto.IngressoDTO;
import br.edu.fiec.provap2_cinema.model.entity.IngressoEntity;
import br.edu.fiec.provap2_cinema.model.entity.SalaEntity;
import br.edu.fiec.provap2_cinema.model.entity.SessaoEntity;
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
public class IngressoService {

    private final IngressoRepository ingressoRepository;
    private final SessaoRepository sessaoRepository;
    private final SalaRepository salaRepository;

    public IngressoEntity createIngresso(IngressoDTO ingressoDTO) {
        ingressoDTO.validar();
        validarSessaoComVaga(ingressoDTO.getSessaoId());
        return ingressoRepository.save(new IngressoEntity(ingressoDTO));
    }

    public List<IngressoEntity> getAllIngressos() {
        return ingressoRepository.findAll();
    }

    public IngressoEntity getIngressoById(Integer id) {
        return ingressoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ingresso não encontrado"));
    }

    public List<IngressoEntity> getAllByNome(String nome) {
        return ingressoRepository.findAllByNomeContainingIgnoreCase(nome);
    }

    public List<IngressoEntity> getAllBySessao(Integer sessaoId) {
        return ingressoRepository.findAllBySessaoId(sessaoId);
    }

    public IngressoEntity updateIngressoById(Integer id, IngressoDTO ingressoDTO) {
        ingressoDTO.validar();
        IngressoEntity ingressoEntity = getIngressoById(id);

        // Só precisa checar vaga se o ingresso estiver mudando de sessão
        if (!ingressoEntity.getSessaoId().equals(ingressoDTO.getSessaoId())) {
            validarSessaoComVaga(ingressoDTO.getSessaoId());
        }

        ingressoEntity.atualizarCom(ingressoDTO);
        return ingressoRepository.save(ingressoEntity);
    }

    public void deleteIngressoById(Integer id) {
        ingressoRepository.delete(getIngressoById(id));
    }

    private void validarSessaoComVaga(Integer sessaoId) {
        SessaoEntity sessao = sessaoRepository.findById(sessaoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sessão não encontrada"));

        SalaEntity sala = salaRepository.findById(sessao.getSalaId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sala não encontrada"));

        if (ingressoRepository.countBySessaoId(sessaoId) >= sala.getCapacidade()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Sessão lotada");
        }
    }
}