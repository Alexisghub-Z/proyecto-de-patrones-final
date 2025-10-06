// src/main/java/org/example/patronesautomovil/model/bridge/FormularioImpl.java
package org.example.patronesautomovil.model.bridge;

/**
 * Interfaz FormularioImpl - Define los métodos de implementación
 * Esta es la interfaz del lado de IMPLEMENTACIÓN del patrón Bridge
 */
public interface FormularioImpl {
    /**
     * Dibuja un texto/etiqueta en el formulario
     */
    void dibujaTexto(String texto);

    /**
     * Administra una zona de entrada de datos
     * @return Contenido ingresado (para HTML es el input, para JavaFX se obtiene después)
     */
    String administraZonaIndicada();

    /**
     * Muestra el formulario completo generado
     * @param contenido Contenido HTML completo o referencia al contenedor JavaFX
     */
    void muestraFormularioCompleto(String contenido);

    /**
     * Obtiene el contenido generado como String
     * Para HTML: código HTML completo
     * Para JavaFX: representación en texto del formulario
     */
    String obtenerContenidoGenerado();
}