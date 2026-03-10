package com.joseph.bancoApp.controller;


import com.joseph.bancoApp.dto.CuentaRequestDTO;
import com.joseph.bancoApp.dto.CuentaResponseDTO;
import com.joseph.bancoApp.service.CuentaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<List<CuentaResponseDTO>> listar(){
        return ResponseEntity.ok(service.listarTodas()); // 200 ok
    }
    // GET /api/cuentas/paginado?page=0&size=2&sort=titular,asc
    @GetMapping("/paginado")
    public ResponseEntity<Page<CuentaResponseDTO>> listarPaginado(Pageable pageable){
        return ResponseEntity.ok(service.listarPaginado(pageable)); // 200 ok
    }

    // GET /api/cuentas/buscar?titular=Joseph
    @GetMapping("/buscar")
    public ResponseEntity<List<CuentaResponseDTO>> buscarPorTitular(
            @RequestParam String titular) {
        return ResponseEntity.ok(service.buscarPorTitular(titular));
    }

    // GET /api/cuentas/saldo?min=1000
    @GetMapping("/saldo")
    public ResponseEntity<List<CuentaResponseDTO>> buscarPorSaldo(
            @RequestParam Double min) {
        return ResponseEntity.ok(service.buscarPorSaldoMayorA(min));
    }

    // GET /api/cuentas/nombre?texto=jos
    @GetMapping("/nombre")
    public ResponseEntity<List<CuentaResponseDTO>> buscarPorNombre(
            @RequestParam String texto) {
        return ResponseEntity.ok(service.buscarPorNombre(texto));
    }

    @PostMapping
    public ResponseEntity<CuentaResponseDTO> crear(@Valid @RequestBody CuentaRequestDTO request){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(request)); // 201 created
    }

    @PutMapping("/{id}")
    public ResponseEntity<CuentaResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody CuentaRequestDTO request){
        return ResponseEntity.ok(service.actualizar(id,request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        service.eliminar(id);
        return ResponseEntity.noContent().build(); // 204 no content
    }

}
