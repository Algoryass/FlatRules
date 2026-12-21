package com.flatrules.repository;

import com.flatrules.model.Piso;
import com.flatrules.model.Votacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VotacionRepository extends JpaRepository<Votacion, Integer> {

    List<Votacion> findByPiso(Piso piso);
}
