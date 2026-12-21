package com.flatrules.service;

import com.flatrules.model.Gasto;
import com.flatrules.model.Piso;
import com.flatrules.model.Tarea;
import com.flatrules.model.Usuario;
import com.flatrules.model.Votacion;
import com.flatrules.repository.GastoRepository;
import com.flatrules.repository.TareaRepository;
import com.flatrules.repository.UsuarioRepository;
import com.flatrules.repository.VotacionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/**
 * Lee los datos de un piso: compañeros, tareas, gastos y votaciones.
 */
@Service
public class PisoDetalleService {

    private final UsuarioRepository usuarioRepository;
    private final TareaRepository tareaRepository;
    private final GastoRepository gastoRepository;
    private final VotacionRepository votacionRepository;

    public PisoDetalleService(UsuarioRepository usuarioRepository,
                              TareaRepository tareaRepository,
                              GastoRepository gastoRepository,
                              VotacionRepository votacionRepository) {
        this.usuarioRepository = usuarioRepository;
        this.tareaRepository = tareaRepository;
        this.gastoRepository = gastoRepository;
        this.votacionRepository = votacionRepository;
    }

    public List<Usuario> usuarios(Piso piso) {
        return usuarioRepository.findByPiso(piso);
    }

    public List<Tarea> tareas(Piso piso) {
        return tareaRepository.findByPiso(piso);
    }

    public List<Gasto> gastos(Piso piso) {
        return gastoRepository.findByPiso(piso);
    }

    public List<Votacion> votaciones(Piso piso) {
        return votacionRepository.findByPiso(piso);
    }

    public BigDecimal totalGastos(Piso piso) {
        BigDecimal total = gastoRepository.totalDelPiso(piso);
        return total == null ? BigDecimal.ZERO : total;
    }

    /**
     * RN5: los gastos se reparten a partes iguales.
     * El reparto no se guarda en la BBDD: se calcula aquí.
     */
    public BigDecimal repartoPorPersona(Piso piso) {
        long personas = usuarioRepository.countByPiso(piso);
        if (personas == 0) {
            return BigDecimal.ZERO;
        }
        return totalGastos(piso).divide(BigDecimal.valueOf(personas), 2, RoundingMode.HALF_UP);
    }
}
