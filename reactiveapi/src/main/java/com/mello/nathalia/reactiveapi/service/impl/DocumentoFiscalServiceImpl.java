package com.mello.nathalia.reactiveapi.service.impl;

import com.mello.nathalia.reactiveapi.model.DocumentoFiscal;
import com.mello.nathalia.reactiveapi.repository.DocumentoFiscalRepository;
import com.mello.nathalia.reactiveapi.service.IDocumentoFiscalService;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.scheduler.Schedulers;

@Service
public class DocumentoFiscalServiceImpl implements IDocumentoFiscalService {

    private final DocumentoFiscalRepository repository;
    private final WebClient webClient;

    public DocumentoFiscalServiceImpl(DocumentoFiscalRepository repository, WebClient webClient) {
        this.repository = repository;
        this.webClient = webClient;
    }

    @Override
    public void realizarAutorizacaoApiExterna(Long idCliente, Integer idServico, String protocolo) {

        webClient.get()
                .uri("https://slowapi.isilab.com.br/api/v1/autorizacao/"+idCliente+"?servico="+idServico)
                .retrieve()
                .bodyToMono(String.class)
                .publishOn(Schedulers.boundedElastic())
                .doOnNext(response -> {
                    System.out.println("Response: " + response);
                    DocumentoFiscal doc = new DocumentoFiscal();
                    doc.setProtocolo(protocolo);
                    doc.setDocumento(response);
                    repository.save(doc);
                })
                .doOnError(throwable
                        -> System.err.println("Error: " + throwable.getMessage()))
                .subscribe();

    }

    @Override
    public DocumentoFiscal consultarPorProtocolo(String protocolo) {
        return repository.findByProtocolo(protocolo).orElse(null);
    }
}
