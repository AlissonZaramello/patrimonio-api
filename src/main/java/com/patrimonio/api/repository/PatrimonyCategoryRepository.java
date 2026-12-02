package com.patrimonio.api.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.patrimonio.api.model.PatrimonyCategory;

public interface PatrimonyCategoryRepository extends JpaRepository<PatrimonyCategory, UUID> {

    boolean existsByCodigoIgnoreCase(String codigo);

    boolean existsByCodigoIgnoreCaseAndIdNot(String codigo, UUID id);

    List<PatrimonyCategory> findByAtivoTrueOrderByNomeAsc();
}
