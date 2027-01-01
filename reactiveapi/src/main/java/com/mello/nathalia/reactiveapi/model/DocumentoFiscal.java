package com.mello.nathalia.reactiveapi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tbl_doc_fiscal")
public class DocumentoFiscal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "protocolo", length = 50, nullable = false)
    private String protocolo;

    @Column(name = "documento", columnDefinition = "TEXT")
    private String documento;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getProtocolo() {
        return protocolo;
    }

    public void setProtocolo(String protocolo) {
        this.protocolo = protocolo;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }
}
