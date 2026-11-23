package br.edu.fiec.provap2_cinema.repository;

import br.edu.fiec.provap2_cinema.model.entity.SalaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalaRepository extends JpaRepository<SalaEntity, Integer> {
}
