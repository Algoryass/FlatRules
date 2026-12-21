package com.flatrules.repository;

import com.flatrules.model.Piso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PisoRepository extends JpaRepository<Piso, Integer> {

    // SELECT p FROM Piso p WHERE p.codigoInvitacion = ?1
    Optional<Piso> findByCodigoInvitacion(String codigoInvitacion);

    // ¿Existe ya un piso con ese código? (RN2: el código es único)
    boolean existsByCodigoInvitacion(String codigoInvitacion);
}
