package com.flatrules.repository;

import com.flatrules.model.Piso;
import com.flatrules.model.Tarea;
import com.flatrules.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TareaRepository extends JpaRepository<Tarea, Integer> {

    List<Tarea> findByPiso(Piso piso);

    // Tareas que le tocan a un usuario
    List<Tarea> findByUsuario(Usuario usuario);

    // Tareas pendientes (hecha = false) o hechas (hecha = true) de un piso
    List<Tarea> findByPisoAndHecha(Piso piso, Boolean hecha);
}
