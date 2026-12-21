package com.flatrules.service;

import com.flatrules.model.Piso;
import com.flatrules.repository.PisoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class PisoService {

    private static final String LETRAS = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";

    private final PisoRepository pisoRepository;

    public PisoService(PisoRepository pisoRepository) {
        this.pisoRepository = pisoRepository;
    }

    public List<Piso> listar() {
        return pisoRepository.findAll();
    }

    public Piso buscarPorId(Integer id) {
        return pisoRepository.findById(id).orElse(null);
    }

    /**
     * RN2: el código de invitación es único.
     * Devuelve true si el código no lo usa ningún otro piso.
     */
    public boolean codigoDisponible(Piso piso) {
        if (piso.getCodigoInvitacion() == null || piso.getCodigoInvitacion().isBlank()) {
            return true; // se generará uno nuevo
        }
        Optional<Piso> otro = pisoRepository.findByCodigoInvitacion(piso.getCodigoInvitacion().trim().toUpperCase());
        return otro.isEmpty() || otro.get().getId().equals(piso.getId());
    }

    @Transactional
    public Piso guardar(Piso piso) {
        if (piso.getCodigoInvitacion() == null || piso.getCodigoInvitacion().isBlank()) {
            piso.setCodigoInvitacion(generarCodigo());
        } else {
            piso.setCodigoInvitacion(piso.getCodigoInvitacion().trim().toUpperCase());
        }
        if (piso.getId() != null) {
            // Al editar se conserva la fecha de creación que ya estaba guardada
            Piso anterior = buscarPorId(piso.getId());
            if (anterior != null) {
                piso.setFechaCreacion(anterior.getFechaCreacion());
            }
        }
        if (piso.getFechaCreacion() == null) {
            piso.setFechaCreacion(LocalDate.now());
        }
        return pisoRepository.save(piso);
    }

    /** Genera un código de 6 caracteres que no exista todavía. */
    private String generarCodigo() {
        Random random = new Random();
        String codigo;
        do {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 6; i++) {
                sb.append(LETRAS.charAt(random.nextInt(LETRAS.length())));
            }
            codigo = sb.toString();
        } while (pisoRepository.existsByCodigoInvitacion(codigo));
        return codigo;
    }
}
