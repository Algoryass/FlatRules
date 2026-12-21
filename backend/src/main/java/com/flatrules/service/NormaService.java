package com.flatrules.service;

import com.flatrules.model.Norma;
import com.flatrules.model.Piso;
import com.flatrules.repository.NormaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class NormaService {

    public static final String PROPUESTA = "propuesta";
    public static final String ACEPTADA = "aceptada";

    private final NormaRepository normaRepository;

    public NormaService(NormaRepository normaRepository) {
        this.normaRepository = normaRepository;
    }

    public List<Norma> listarPorPiso(Piso piso) {
        return normaRepository.findByPiso(piso);
    }

    public Norma buscarPorId(Integer id) {
        return normaRepository.findById(id).orElse(null);
    }

    @Transactional
    public Norma guardar(Norma norma) {
        return normaRepository.save(norma);
    }

    /** Pasa una norma de "propuesta" a "aceptada". */
    @Transactional
    public void aceptar(Norma norma) {
        norma.setEstado(ACEPTADA);
        normaRepository.save(norma);
    }

    @Transactional
    public void eliminar(Norma norma) {
        normaRepository.delete(norma);
    }
}
