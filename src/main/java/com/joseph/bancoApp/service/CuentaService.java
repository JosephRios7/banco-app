package com.joseph.bancoApp.service;

import com.joseph.bancoApp.exception.RecursoNoEncontradoException;
import com.joseph.bancoApp.model.Cuenta;
import com.joseph.bancoApp.repository.CuentaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CuentaService {

    private final CuentaRepository repo;

    public CuentaService(CuentaRepository repo){
        this.repo = repo;
    }

    public List<Cuenta> listarTodas(){
        return repo.findAll();
    }

    public Cuenta crear(Cuenta cuenta){
        return repo.save(cuenta);
    }

    public Cuenta actualizar(Long id, Cuenta datos){
        Cuenta cuenta = repo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Cuenta con id " + id + " no encontrada"));
        cuenta.setTitular(datos.getTitular());
        cuenta.setSaldo(datos.getSaldo());
        return repo.save(cuenta);
    }

    public void eliminar(Long id){
        repo.deleteById(id);
    }
}
