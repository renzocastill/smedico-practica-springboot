package com.imb2026.smedico.repository;


import com.imb2026.smedico.entity.HabPaciente;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HabPacienteRepository extends JpaRepository<HabPaciente, Long> {
	
	Optional<HabPaciente> findByIdentificadorLegibleIgnoreCase(String identificadorLegible);

    List<HabPaciente> findByFechaVigenciaGreaterThanEqual(LocalDate fecha);

    List<HabPaciente> findByFechaVigenciaLessThan(LocalDate fecha);

    // Buscar habitaciones por sector
    List<HabPaciente> findBySectorIgnoreCase(String sector);

    // Contar habitaciones por piso
    Long countBySectorIgnoreCase(String piso);
}