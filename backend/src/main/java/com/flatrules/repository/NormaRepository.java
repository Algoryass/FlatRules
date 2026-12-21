package com.flatrules.repository;

import com.flatrules.model.Norma;
import com.flatrules.model.Piso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NormaRepository extends JpaRepository<Norma, Integer> {

    List<Norma> findByPiso(Piso piso);

    // Ej.: solo las normas aceptadas de un piso
    List<Norma> findByPisoAndEstado(Piso piso, String estado);
}
