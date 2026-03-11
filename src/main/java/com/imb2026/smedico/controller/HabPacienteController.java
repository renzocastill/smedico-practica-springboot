package com.imb2026.smedico.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.imb2026.smedico.dto.errors.ApiResponseSuccessDto;
import com.imb2026.smedico.dto.request.HabPacienteRequestDTO;
import com.imb2026.smedico.dto.response.HabPacienteResponseDTO;
import com.imb2026.smedico.entity.HabPaciente;
import com.imb2026.smedico.mapper.HabPacienteMapper;
import com.imb2026.smedico.service.HabPacienteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/habitaciones")
public class HabPacienteController {

    private final HabPacienteService service;

    public HabPacienteController(HabPacienteService service) {
        this.service = service;
    }

    /** Helper para respuestas estándar */
    private <T> ResponseEntity<ApiResponseSuccessDto<T>> buildResponse(String message, T data, HttpStatus status) {
        ApiResponseSuccessDto<T> resp = new ApiResponseSuccessDto<>(true, message, data);
        return ResponseEntity.status(status).body(resp);
    }

    /**  Obtener todas las habitaciones */
    @GetMapping
    public ResponseEntity<ApiResponseSuccessDto<List<HabPacienteResponseDTO>>> getAll() {
        List<HabPaciente> entidades = service.findAll();
        List<HabPacienteResponseDTO> lista = entidades.stream()
                .map(HabPacienteMapper::toResponseDto)
                .collect(Collectors.toList());
        return buildResponse("Listado de habitaciones obtenido correctamente", lista, HttpStatus.OK);
    }

    /**  Obtener una habitación por ID */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseSuccessDto<HabPacienteResponseDTO>> getHabitacionById(@PathVariable Long id) {
        HabPaciente entidad = service.findById(id);
        HabPacienteResponseDTO dto = HabPacienteMapper.toResponseDto(entidad);
        return buildResponse("Habitación encontrada correctamente", dto, HttpStatus.OK);
    }

    /**  Crear una habitación */
    @PostMapping
    public ResponseEntity<ApiResponseSuccessDto<HabPacienteResponseDTO>> createHabitacion(
            @Valid @RequestBody HabPacienteRequestDTO dto) {

        HabPaciente entidad = HabPacienteMapper.fromDto(dto);
        HabPaciente creada = service.save(entidad);
        HabPacienteResponseDTO response = HabPacienteMapper.toResponseDto(creada);

        return buildResponse("Habitación creada correctamente", response, HttpStatus.CREATED);
    }

    /**  Actualizar una habitación */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseSuccessDto<HabPacienteResponseDTO>> updateHabitacion(
            @PathVariable Long id,
            @Valid @RequestBody HabPacienteRequestDTO dto) {

        HabPaciente entidad = HabPacienteMapper.fromDto(dto);
        entidad.setId(id);
        HabPaciente actualizada = service.update(id, dto);
        HabPacienteResponseDTO response = HabPacienteMapper.toResponseDto(actualizada);

        return buildResponse("Habitación actualizada correctamente", response, HttpStatus.OK);
    }

    /**  Eliminar una habitación */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseSuccessDto<String>> deleteHabitacion(@PathVariable Long id) {
        service.deleteById(id);
        return buildResponse("Habitación eliminada correctamente", "ID eliminado: " + id, HttpStatus.OK);
    }

    /**  Buscar por sector */
    @GetMapping("/sector/{sector}")
    public ResponseEntity<ApiResponseSuccessDto<List<HabPacienteResponseDTO>>> getBySector(@PathVariable String sector) {
        List<HabPaciente> entidades = service.findBySectorIgnoreCase(sector);
        List<HabPacienteResponseDTO> lista = entidades.stream()
                .map(HabPacienteMapper::toResponseDto)
                .collect(Collectors.toList());
        return buildResponse("Habitaciones del sector: " + sector, lista, HttpStatus.OK);
    }

    /** Contar habitaciones por sector */
    @GetMapping("/count/sector/{sector}")
    public ResponseEntity<ApiResponseSuccessDto<Long>> countBySector(@PathVariable String sector) {
        Long cantidad = service.countBySectorIgnoreCase(sector);
        return buildResponse("Cantidad de habitaciones en el sector: " + sector, cantidad, HttpStatus.OK);
    }
    
    @GetMapping("/vigentes")
    public ResponseEntity<List<HabPacienteResponseDTO>> getVigentes() {
        LocalDate hoy = LocalDate.now();
        List<HabPacienteResponseDTO> lista = service.findByFechaVigenciaGreaterThanEqual(hoy)
            .stream()
            .map(HabPacienteMapper::toResponseDto)
            .toList();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/vencidos")
    public ResponseEntity<List<HabPacienteResponseDTO>> getVencidos() {
        LocalDate hoy = LocalDate.now();
        List<HabPacienteResponseDTO> lista = service.findByFechaVigenciaLessThan(hoy)
            .stream()
            .map(HabPacienteMapper::toResponseDto)
            .toList();
        return ResponseEntity.ok(lista);
    }
    
}