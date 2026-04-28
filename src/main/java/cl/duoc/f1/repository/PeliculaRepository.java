package cl.duoc.f1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.duoc.f1.entity.PeliculaEntity;

@Repository

public interface PeliculaRepository extends JpaRepository<PeliculaEntity, Integer> {

}
