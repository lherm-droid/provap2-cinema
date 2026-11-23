package br.edu.fiec.provap2_cinema.controller;

import br.edu.fiec.provap2_cinema.model.dto.SessaoDTO;
import br.edu.fiec.provap2_cinema.model.entity.SessaoEntity;
import br.edu.fiec.provap2_cinema.service.SessaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequiredArgsConstructor
@RequestMapping("sessao")
public class SessaoController {

    private final SessaoService sessaoService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping(consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
    public SessaoEntity createSessao(@Valid @RequestBody SessaoDTO sessaoDTO) {
        return sessaoService.createSessao(sessaoDTO);
    }

    @GetMapping(produces = APPLICATION_JSON_VALUE)
    public List<SessaoEntity> findAllSessoes() {
        return sessaoService.getAllSessoes();
    }

    @GetMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE)
    public SessaoEntity findSessaoById(@PathVariable Integer id) {
        return sessaoService.getSessaoById(id);
    }

    @PutMapping(value = "/{id}", consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
    public SessaoEntity updateSessaoById(@PathVariable Integer id, @Valid @RequestBody SessaoDTO sessaoDTO) {
        return sessaoService.updateSessaoById(id, sessaoDTO);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteSessaoById(@PathVariable Integer id) {
        sessaoService.deleteSessaoById(id);
    }
}
