package com.mello.nathalia.reactiveapi.repository;

import com.mello.nathalia.reactiveapi.model.DocumentoFiscal;
import org.springframework.data.repository.ListCrudRepository;

import java.util.Optional;

public interface DocumentoFiscalRepository extends ListCrudRepository<DocumentoFiscal, Integer> {

    public Optional<DocumentoFiscal> findByProtocolo(String protocolo);
}
