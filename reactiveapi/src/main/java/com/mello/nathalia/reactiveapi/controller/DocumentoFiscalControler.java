package com.mello.nathalia.reactiveapi.controller;

import com.mello.nathalia.reactiveapi.dto.ProtocoloResponse;
import com.mello.nathalia.reactiveapi.dto.RequisicaoRequest;
import com.mello.nathalia.reactiveapi.model.DocumentoFiscal;
import com.mello.nathalia.reactiveapi.service.IDocumentoFiscalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
public class DocumentoFiscalControler {

    private final IDocumentoFiscalService service;

    public DocumentoFiscalControler(IDocumentoFiscalService service) {
        this.service = service;
    }

    @GetMapping("/consultar/{protocolo}")
    public ResponseEntity<DocumentoFiscal> consultar(@PathVariable String protocolo) {
        return ResponseEntity.ok(service.consultarPorProtocolo(protocolo));
    }

    @PostMapping("/solicitar")
    public Mono<ResponseEntity<ProtocoloResponse>> solicitar(@RequestBody RequisicaoRequest requisicao) {
        String idProtocolo = UUID.randomUUID().toString();
        service.realizarAutorizacaoApiExterna(requisicao.idCliente(), requisicao.idServico(), idProtocolo);
        return Mono.just(ResponseEntity.accepted().body(new ProtocoloResponse(idProtocolo)));
    }

}
