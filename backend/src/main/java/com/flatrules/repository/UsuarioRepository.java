package com.flatrules.repository;

import com.flatrules.model.Piso;
import com.flatrules.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    // RN2: el email no se repite
    Optional<Usuario> findByEmail(String email);

    // Compañeros de un piso
    List<Usuario> findByPiso(Piso piso);

    long countByPiso(Piso piso);
}
