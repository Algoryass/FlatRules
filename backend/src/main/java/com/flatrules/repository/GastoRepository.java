package com.flatrules.repository;

import com.flatrules.model.Gasto;
import com.flatrules.model.Piso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface GastoRepository extends JpaRepository<Gasto, Integer> {

    List<Gasto> findByPiso(Piso piso);

    // Consulta JPQL: suma de todos los gastos de un piso
    @Query("SELECT SUM(g.importe) FROM Gasto g WHERE g.piso = :piso")
    BigDecimal totalDelPiso(@Param("piso") Piso piso);
}
