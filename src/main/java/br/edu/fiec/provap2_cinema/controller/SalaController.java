package br.edu.fiec.provap2_cinema.controller;

import br.edu.fiec.provap2_cinema.model.dto.SalaDTO;
import br.edu.fiec.provap2_cinema.model.entity.SalaEntity;
import br.edu.fiec.provap2_cinema.service.SalaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequiredArgsConstructor
@RequestMapping("sala")
public class SalaController {

    private final SalaService salaService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping(consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
    public SalaEntity createSala(@Valid @RequestBody SalaDTO salaDTO) {
        return salaService.createSala(salaDTO);
    }

    @GetMapping(produces = APPLICATION_JSON_VALUE)
    public List<SalaEntity> findAllSalas() {
        return salaService.getAllSalas();
    }

    @GetMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE)
    public SalaEntity findSalaById(@PathVariable Integer id) {
        return salaService.getSalaById(id);
    }

    @PutMapping(value = "/{id}", consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
    public SalaEntity updateSalaById(@PathVariable Integer id, @Valid @RequestBody SalaDTO salaDTO) {
        return salaService.updateSalaById(id, salaDTO);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteSalaById(@PathVariable Integer id) {
        salaService.deleteSalaById(id);
    }
}
