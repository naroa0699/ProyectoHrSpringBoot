package com.curso.ProyectoHrSpringBoot.repositorios;
import com.curso.ProyectoHrSpringBoot.dominio.JobHistory;
import com.curso.ProyectoHrSpringBoot.dominio.JobHistoryId; // Importamos la clase ID
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
// Nota importante: El segundo genérico NO es Long, es JobHistoryId
public interface JobHistoryRepository extends JpaRepository<JobHistory, JobHistoryId> {

}

