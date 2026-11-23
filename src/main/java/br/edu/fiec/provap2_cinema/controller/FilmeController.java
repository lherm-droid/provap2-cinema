package br.edu.fiec.provap2_cinema.controller;

import br.edu.fiec.provap2_cinema.model.dto.FilmeDTO;
import br.edu.fiec.provap2_cinema.model.entity.FilmeEntity;
import br.edu.fiec.provap2_cinema.service.FilmeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequiredArgsConstructor
@RequestMapping("filme")
public class FilmeController {

    private final FilmeService filmeService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping(consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
    public FilmeEntity createFilme(@Valid @RequestBody FilmeDTO filmeDTO) {
        return filmeService.createFilme(filmeDTO);
    }

    @GetMapping(value = "all", produces = APPLICATION_JSON_VALUE)
    public List<FilmeEntity> getAllFilmes() {
        return filmeService.getAllFilmes();
    }

    @GetMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE)
    public FilmeEntity findFilmeById(@PathVariable Integer id) {
        return filmeService.getFilmeById(id);
    }

    @GetMapping(value = "/titulo", produces = APPLICATION_JSON_VALUE)
    public List<FilmeEntity> findAllFilmeByTitulo(@RequestParam String titulo) {
        return filmeService.findAllByTitulo(titulo);
    }

    @GetMapping(value = "/genero", produces = APPLICATION_JSON_VALUE)
    public List<FilmeEntity> findAllFilmeByGenero(@RequestParam String genero) {
        return filmeService.findAllByGenero(genero);
    }

    @PutMapping(value = "/{id}", consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
    public FilmeEntity updateFilmeById(@PathVariable Integer id, @Valid @RequestBody FilmeDTO filmeDTO) {
        return filmeService.updateFilmeById(id, filmeDTO);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteFilmeById(@PathVariable Integer id) {
        filmeService.deleteFilmeById(id);
    }
}
