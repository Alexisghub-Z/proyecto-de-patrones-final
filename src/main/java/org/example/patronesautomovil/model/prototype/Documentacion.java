package org.example.patronesautomovil.model.prototype;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase abstracta Documentacion - Cliente del patrón Prototype
 * Contiene una colección de documentos (prototipos)
 */
public abstract class Documentacion {
    protected List<Documento> documentos;

    public Documentacion() {
        this.documentos = new ArrayList<>();
    }

    public List<Documento> getDocumentos() {
        return documentos;
    }

    public void setDocumentos(List<Documento> documentos) {
        this.documentos = documentos;
    }

    public int cantidadDocumentos() {
        return documentos.size();
    }
}