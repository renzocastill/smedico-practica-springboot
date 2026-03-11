package com.imb2026.smedico.service;

import java.time.LocalDate;
import java.util.List;
import com.imb2026.smedico.dto.request.HabPacienteRequestDTO;
import com.imb2026.smedico.entity.HabPaciente;

public interface HabPacienteService {

    // Obtener todas las habitaciones
    List<HabPaciente> findAll();

    // Crear una nueva habitación
    HabPaciente create(HabPaciente habitacionPaciente);

    // Actualizar una habitación existente
    HabPaciente update(Long id, HabPacienteRequestDTO dto);
    
    List<HabPaciente> findByFechaVigenciaGreaterThanEqual(LocalDate fecha);
    
    List<HabPaciente> findByFechaVigenciaLessThan(LocalDate fecha);
        
    // Buscar habitación por ID
    HabPaciente findById(Long id);
    
    List<HabPaciente> findBySectorIgnoreCase(String sector);
    
   
    Long countBySectorIgnoreCase(String sector);


    // Verificar existencia por ID
    boolean existsById(Long id);

    // Eliminar habitación por ID
    void deleteById(Long id);

	HabPaciente save(HabPaciente entity);
}