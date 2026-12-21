package com.flatrules.repository;

import com.flatrules.model.Usuario;
import com.flatrules.model.Votacion;
import com.flatrules.model.Voto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VotoRepository extends JpaRepository<Voto, Integer> {

    List<Voto> findByVotacion(Votacion votacion);

    // RN6: ¿este usuario ya ha votado en esta votación?
    boolean existsByVotacionAndUsuario(Votacion votacion, Usuario usuario);

    // Cuántos "sí" (true) o "no" (false) tiene una votación
    long countByVotacionAndRespuesta(Votacion votacion, Boolean respuesta);
}
