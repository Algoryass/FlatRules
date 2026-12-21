package com.flatrules.service;

import com.flatrules.repository.*;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Cuenta las filas de cada tabla. Sirve para comprobar
 * en la página de inicio que la conexión con MySQL funciona.
 */
@Service
public class EstadoBaseDatosService {

    private final PisoRepository pisoRepository;
    private final UsuarioRepository usuarioRepository;
    private final NormaRepository normaRepository;
    private final TareaRepository tareaRepository;
    private final GastoRepository gastoRepository;
    private final VotacionRepository votacionRepository;
    private final VotoRepository votoRepository;

    public EstadoBaseDatosService(PisoRepository pisoRepository,
                                  UsuarioRepository usuarioRepository,
                                  NormaRepository normaRepository,
                                  TareaRepository tareaRepository,
                                  GastoRepository gastoRepository,
                                  VotacionRepository votacionRepository,
                                  VotoRepository votoRepository) {
        this.pisoRepository = pisoRepository;
        this.usuarioRepository = usuarioRepository;
        this.normaRepository = normaRepository;
        this.tareaRepository = tareaRepository;
        this.gastoRepository = gastoRepository;
        this.votacionRepository = votacionRepository;
        this.votoRepository = votoRepository;
    }

    public Map<String, Long> filasPorTabla() {
        Map<String, Long> filas = new LinkedHashMap<>();
        filas.put("piso", pisoRepository.count());
        filas.put("usuario", usuarioRepository.count());
        filas.put("norma", normaRepository.count());
        filas.put("tarea", tareaRepository.count());
        filas.put("gasto", gastoRepository.count());
        filas.put("votacion", votacionRepository.count());
        filas.put("voto", votoRepository.count());
        return filas;
    }
}
