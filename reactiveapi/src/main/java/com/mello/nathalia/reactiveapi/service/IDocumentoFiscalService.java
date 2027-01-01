package com.mello.nathalia.reactiveapi.service;

import com.mello.nathalia.reactiveapi.model.DocumentoFiscal;

public interface IDocumentoFiscalService {

    public void realizarAutorizacaoApiExterna(Long idCliente, Integer idServico, String protocolo);
    public DocumentoFiscal consultarPorProtocolo(String protocolo);
}
