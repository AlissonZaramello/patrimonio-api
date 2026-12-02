package com.patrimonio.api.service;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.patrimonio.api.dto.PatrimonyCategoryRequestDTO;
import com.patrimonio.api.dto.PatrimonyCategoryResponseDTO;
import com.patrimonio.api.model.PatrimonyCategory;
import com.patrimonio.api.repository.PatrimonyCategoryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PatrimonyCategoryService {

    private final PatrimonyCategoryRepository categoriaRepository;

    @Transactional(readOnly = true)
    public List<PatrimonyCategoryResponseDTO> listarTodas() {
        return categoriaRepository.findAll().stream()
                .sorted((a, b) -> a.getNome().compareToIgnoreCase(b.getNome()))
                .map(PatrimonyCategoryResponseDTO::fromEntity)
                .toList();
    }

    @Transactional
    public PatrimonyCategoryResponseDTO criar(PatrimonyCategoryRequestDTO dados) {

        String codigo = dados.codigo().trim().toUpperCase();
        String nome = dados.nome().trim();

        if (categoriaRepository.existsByCodigoIgnoreCase(codigo)) {

            throw new ResponseStatusException(HttpStatus.CONFLICT, "Já existe uma categoria com este código.");
        }

        PatrimonyCategory categoria = new PatrimonyCategory();

        categoria.setCodigo(codigo);
        categoria.setNome(nome);
        categoria.setDescricao(dados.descricao() == null ? null : dados.descricao().trim());
        categoria.setPeriodicidadeMeses(dados.periodicidadeMeses());
        categoria.setAtivo(true);

        return PatrimonyCategoryResponseDTO.fromEntity(categoriaRepository.save(categoria));
    }

    @Transactional
    public PatrimonyCategoryResponseDTO atualizar(UUID id, PatrimonyCategoryRequestDTO dados) {

        PatrimonyCategory categoria = buscarCategoria(id);

        String codigo = dados.codigo().trim().toUpperCase();
        String nome = dados.nome().trim();

        if (categoriaRepository.existsByCodigoIgnoreCaseAndIdNot(codigo, id)) {

            throw new ResponseStatusException(HttpStatus.CONFLICT, "Já existe outra categoria com este código.");
        }

        categoria.setCodigo(codigo);
        categoria.setNome(nome);
        categoria.setDescricao(dados.descricao() == null ? null : dados.descricao().trim());
        categoria.setPeriodicidadeMeses(dados.periodicidadeMeses());

        return PatrimonyCategoryResponseDTO.fromEntity(categoriaRepository.save(categoria));
    }

    @Transactional
    public PatrimonyCategoryResponseDTO alterarSituacao(UUID id, boolean ativo) {

        PatrimonyCategory categoria = buscarCategoria(id);

        categoria.setAtivo(ativo);

        return PatrimonyCategoryResponseDTO.fromEntity(categoriaRepository.save(categoria));
    }

    private PatrimonyCategory buscarCategoria(UUID id) {
        
        return categoriaRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoria de patrimônio não encontrada."));
    }
}