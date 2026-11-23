package br.edu.fiec.provap2_cinema.controller;

import br.edu.fiec.provap2_cinema.model.dto.IngressoDTO;
import br.edu.fiec.provap2_cinema.model.entity.IngressoEntity;
import br.edu.fiec.provap2_cinema.service.IngressoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequiredArgsConstructor
@RequestMapping("ingresso")
public class IngressoController {

    private final IngressoService ingressoService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping(consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
    public IngressoEntity createIngresso(@Valid @RequestBody IngressoDTO ingressoDTO) {
        return ingressoService.createIngresso(ingressoDTO);
    }

    @GetMapping(produces = APPLICATION_JSON_VALUE)
    public List<IngressoEntity> findAllIngressos() {
        return ingressoService.getAllIngressos();
    }

    @GetMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE)
    public IngressoEntity findIngressoById(@PathVariable Integer id) {
        return ingressoService.getIngressoById(id);
    }

    @GetMapping(value = "/nome", produces = APPLICATION_JSON_VALUE)
    public List<IngressoEntity> findIngressoByNome(@RequestParam String nome) {
        return ingressoService.getAllByNome(nome);
    }

    @GetMapping(value = "/sessao", produces = APPLICATION_JSON_VALUE)
    public List<IngressoEntity> findIngressoBySessao(@RequestParam Integer sessaoId) {
        return ingressoService.getAllBySessao(sessaoId);
    }

    @PutMapping(value = "/{id}", consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
    public IngressoEntity updateIngressoById(@PathVariable Integer id, @Valid @RequestBody IngressoDTO ingressoDTO) {
        return ingressoService.updateIngressoById(id, ingressoDTO);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteIngressoById(@PathVariable Integer id) {
        ingressoService.deleteIngressoById(id);
    }
}
