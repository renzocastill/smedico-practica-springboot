package com.imb2026.smedico.service.jpa;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.imb2026.smedico.dto.request.HabPacienteRequestDTO;
import com.imb2026.smedico.entity.HabPaciente;
import com.imb2026.smedico.exception.ResourceNoutFoundException;
import com.imb2026.smedico.repository.HabPacienteRepository;
import com.imb2026.smedico.service.HabPacienteService;

@Service
public class HabPacienteServiceImpl implements HabPacienteService {

    @Autowired
    private HabPacienteRepository habitacionRepository;

    @Override
    public List<HabPaciente> findAll() {
        return habitacionRepository.findAll();
    }

    @Override
    public HabPaciente findById(Long id) {
        return habitacionRepository.findById(id)
                .orElseThrow(() -> new ResourceNoutFoundException("Habitación no encontrada con ID " + id));
    }

    @Override
    public HabPaciente create(HabPaciente habitacion) {
    	habitacionRepository.findByIdentificadorLegibleIgnoreCase(habitacion.getIdentificadorLegible())
        .ifPresent(h -> {
            throw new RuntimeException("identificadorLegible duplicado");
        });

    return habitacionRepository.save(habitacion);
    }
    
    @Override
    public List<HabPaciente> findByFechaVigenciaGreaterThanEqual(LocalDate fecha) {
        return habitacionRepository.findByFechaVigenciaGreaterThanEqual(fecha);
    }

    @Override
    public List<HabPaciente> findByFechaVigenciaLessThan(LocalDate fecha) {
        return habitacionRepository.findByFechaVigenciaLessThan(fecha);
    }
    

    @Override
    public HabPaciente update(Long id, HabPacienteRequestDTO dto) {
        if (!habitacionRepository.existsById(id)) {
            throw new ResourceNoutFoundException(
                    "No se puede actualizar. La habitación con ID " + id + " no existe.");
        }

        HabPaciente habitacion = findById(id);
        mapearDTO(habitacion, dto);
        habitacion.setId(id);

        return habitacionRepository.save(habitacion);
    }

    @Override
    public void deleteById(Long id) {
        if (!habitacionRepository.existsById(id)) {
            throw new ResourceNoutFoundException(
                    "No se puede eliminar. La habitación con ID " + id + " no existe.");
        }
        habitacionRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return habitacionRepository.existsById(id);
    }

    @Override
    public List<HabPaciente> findBySectorIgnoreCase(String sector) {
        return habitacionRepository.findBySectorIgnoreCase(sector);
    }

    @Override
    public Long countBySectorIgnoreCase(String sector) {
        return habitacionRepository.countBySectorIgnoreCase(sector);
    }
    

    // Método helper para mapear DTO - entidad
    private void mapearDTO(HabPaciente h, HabPacienteRequestDTO dto) {
        h.setNumeroHabitacion(dto.getNumeroHabitacion());
        h.setPiso(dto.getPiso());
        h.setSector(dto.getSector());
        h.setCamasDisponibles(dto.getCamasDisponibles());
        h.setDescripcion(dto.getDescripcion());
    }

	@Override
	public HabPaciente save(HabPaciente entity) {
		return habitacionRepository.save(entity);
	}
}

