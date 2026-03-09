package com.joseph.bancoApp.controller;


import com.joseph.bancoApp.model.Cuenta;
import com.joseph.bancoApp.service.CuentaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cuentas")
public class CuentaController {
    private final CuentaService service;
    public CuentaController(CuentaService service){
        this.service = service;
    }

    @GetMapping
    public List<Cuenta> listar(){
        return service.listarTodas();
    }

    @PostMapping
    public Cuenta crear(@Valid @RequestBody Cuenta cuenta){
        return service.crear(cuenta);
    }

    @PutMapping("/{id}")
    public Cuenta actualizar(@PathVariable Long id,@Valid @RequestBody Cuenta datos){
        return service.actualizar(id,datos);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }

}
