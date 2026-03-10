package com.joseph.bancoApp.service;

import com.joseph.bancoApp.dto.CuentaRequestDTO;
import com.joseph.bancoApp.dto.CuentaResponseDTO;
import com.joseph.bancoApp.exception.RecursoNoEncontradoException;
import com.joseph.bancoApp.model.Cuenta;
import com.joseph.bancoApp.repository.CuentaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CuentaService {

    private final CuentaRepository repo;

    public CuentaService(CuentaRepository repo){
        this.repo = repo;
    }

    public Page<CuentaResponseDTO> listarPaginado(Pageable pageable){
        return repo.findAll(pageable).map(this::toDTO);
    }

    //Convierte Entidad en ResponseDTO
    private CuentaResponseDTO toDTO(Cuenta cuenta){
        CuentaResponseDTO dto = new CuentaResponseDTO();
        dto.setId(cuenta.getId());
        dto.setSaldo(cuenta.getSaldo());
        dto.setTitular(cuenta.getTitular());
        return dto;
    }

    public List<CuentaResponseDTO> listarTodas(){
        return repo.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    public List<CuentaResponseDTO> buscarPorTitular(String titular) {
        return repo.findByTitular(titular).stream()
                .map(this::toDTO)
                .toList();
    }

    public List<CuentaResponseDTO> buscarPorSaldoMayorA(Double monto) {
        return repo.findBySaldoGreaterThan(monto).stream()
                .map(this::toDTO)
                .toList();
    }

    public List<CuentaResponseDTO> buscarPorNombre(String texto) {
        return repo.findByTitularContainingIgnoreCase(texto).stream()
                .map(this::toDTO)
                .toList();
    }
    public CuentaResponseDTO crear(CuentaRequestDTO request){
        Cuenta cuenta = new Cuenta();
        cuenta.setTitular(request.getTitular());
        cuenta.setSaldo(request.getSaldo());
        return toDTO(repo.save(cuenta));
    }

    public CuentaResponseDTO actualizar(Long id, CuentaRequestDTO request){
        Cuenta cuenta = repo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Cuenta con id " + id + " no encontrada"));
        cuenta.setTitular(request.getTitular());
        cuenta.setSaldo(request.getSaldo());
        return toDTO(repo.save(cuenta));
    }

    public void eliminar(Long id){
        if (!repo.existsById(id)){
            throw new RecursoNoEncontradoException("Cuenta con id " + id + " no encontrada");
        }
        repo.deleteById(id);
    }
}
