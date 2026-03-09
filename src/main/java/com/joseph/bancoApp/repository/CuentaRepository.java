package com.joseph.bancoApp.repository;

import com.joseph.bancoApp.model.Cuenta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CuentaRepository extends JpaRepository<Cuenta, Long> {
    // Spring genera: SELECT * FROM cuentas WHERE titular = ?
    List<Cuenta> findByTitular(String titular);

    // SELECT * FROM cuentas WHERE saldo > ?
    List<Cuenta> findBySaldoGreaterThan(Double monto);

    // SELECT * FROM cuentas WHERE titular = ? AND saldo > ?
    List<Cuenta> findByTitularAndSaldoGreaterThan(String titular, Double monto);

    // SELECT * FROM cuentas WHERE titular LIKE %?%
    List<Cuenta> findByTitularContainingIgnoreCase(String texto);
}
