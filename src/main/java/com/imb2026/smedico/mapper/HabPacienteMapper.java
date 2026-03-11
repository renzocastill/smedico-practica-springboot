package com.imb2026.smedico.mapper;


import com.imb2026.smedico.dto.request.HabPacienteRequestDTO;
import com.imb2026.smedico.dto.response.HabPacienteResponseDTO;
import com.imb2026.smedico.entity.HabPaciente;

public class HabPacienteMapper {

    //  Convierte un DTO de request a entidad
    public static HabPaciente fromDto(HabPacienteRequestDTO dto) {
        HabPaciente entidad = new HabPaciente();
        entidad.setNumeroHabitacion(dto.getNumeroHabitacion());
        entidad.setPiso(dto.getPiso());
        entidad.setSector(dto.getSector());
        entidad.setCamasDisponibles(dto.getCamasDisponibles());
        entidad.setDescripcion(dto.getDescripcion());
        entidad.setIdentificadorLegible(dto.getIdentificadorLegible());
        entidad.setFechaVigencia(dto.getFechaVigencia());
        return entidad;
    }

    //  Convierte una entidad a DTO de respuesta
    public static HabPacienteResponseDTO toResponseDto(HabPaciente entidad) {
            return new HabPacienteResponseDTO(
            entidad.getId(),
            entidad.getNumeroHabitacion(),
            entidad.getPiso(),
            entidad.getSector(),
            entidad.getCamasDisponibles(),
            entidad.getDescripcion(),
            entidad.getIdentificadorLegible(),
            entidad.getFechaVigencia(),
            entidad.getVersion()
            );
    }
}