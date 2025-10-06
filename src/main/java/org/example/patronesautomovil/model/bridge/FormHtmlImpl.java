// src/main/java/org/example/patronesautomovil/model/bridge/FormHtmlImpl.java
package org.example.patronesautomovil.model.bridge;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * FormHtmlImpl - Implementación concreta que genera formularios en HTML
 */
public class FormHtmlImpl implements FormularioImpl {
    private StringBuilder htmlContent;
    private int campoContador = 0;

    public FormHtmlImpl() {
        this.htmlContent = new StringBuilder();
        inicializarHtml();
    }

    private void inicializarHtml() {
        htmlContent.append("<!DOCTYPE html>\n");
        htmlContent.append("<html lang='es'>\n<head>\n");
        htmlContent.append("<meta charset='UTF-8'>\n");
        htmlContent.append("<meta name='viewport' content='width=device-width, initial-scale=1.0'>\n");
        htmlContent.append("<title>Formulario de Matriculación</title>\n");
        htmlContent.append("<style>\n");
        htmlContent.append(obtenerEstilosCSS());
        htmlContent.append("</style>\n</head>\n<body>\n");
        htmlContent.append("<div class='container'>\n");
    }

    private String obtenerEstilosCSS() {
        return """
            * {
                margin: 0;
                padding: 0;
                box-sizing: border-box;
            }
            body {
                font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                padding: 20px;
                min-height: 100vh;
            }
            .container {
                max-width: 800px;
                margin: 0 auto;
                background: white;
                padding: 40px;
                border-radius: 15px;
                box-shadow: 0 20px 60px rgba(0,0,0,0.3);
            }
            .header {
                text-align: center;
                margin-bottom: 30px;
                padding-bottom: 20px;
                border-bottom: 3px solid #3498db;
            }
            .header h1 {
                color: #2c3e50;
                font-size: 32px;
                margin-bottom: 10px;
            }
            .header p {
                color: #7f8c8d;
                font-size: 14px;
            }
            .form-group {
                margin-bottom: 20px;
            }
            .form-label {
                display: block;
                color: #34495e;
                font-weight: 600;
                margin-bottom: 8px;
                font-size: 14px;
            }
            .form-input {
                width: 100%;
                padding: 12px 15px;
                border: 2px solid #ecf0f1;
                border-radius: 8px;
                font-size: 15px;
                transition: all 0.3s;
                background: #f8f9fa;
            }
            .form-input:focus {
                outline: none;
                border-color: #3498db;
                background: white;
            }
            .info-box {
                background: #ecf0f1;
                padding: 15px;
                border-radius: 8px;
                margin: 20px 0;
                border-left: 4px solid #3498db;
            }
            .info-box strong {
                color: #2c3e50;
            }
            .footer {
                margin-top: 30px;
                padding-top: 20px;
                border-top: 2px solid #ecf0f1;
                text-align: center;
                color: #95a5a6;
                font-size: 12px;
            }
            .badge {
                display: inline-block;
                padding: 5px 10px;
                background: #3498db;
                color: white;
                border-radius: 5px;
                font-size: 12px;
                margin-right: 10px;
            }
            @media print {
                body {
                    background: white;
                    padding: 0;
                }
                .container {
                    box-shadow: none;
                }
            }
        """;
    }

    @Override
    public void dibujaTexto(String texto) {
        htmlContent.append("<div class='form-group'>\n");
        htmlContent.append("<label class='form-label'>").append(texto).append("</label>\n");
    }

    @Override
    public String administraZonaIndicada() {
        campoContador++;
        String inputHtml = "<input type='text' class='form-input' " +
                "id='campo" + campoContador + "' " +
                "placeholder='Ingrese el valor'>\n";
        htmlContent.append(inputHtml);
        htmlContent.append("</div>\n");
        return inputHtml;
    }

    @Override
    public void muestraFormularioCompleto(String contenido) {
        // El contenido ya está siendo construido en htmlContent
        // Este método finaliza el HTML
        finalizarHtml();
    }

    private void finalizarHtml() {
        htmlContent.append("</div>\n"); // Cierra container
        htmlContent.append("<div class='footer'>\n");
        htmlContent.append("<p>Formulario generado el ");
        htmlContent.append(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        htmlContent.append("</p>\n");
        htmlContent.append("<p>Sistema de Venta de Vehículos - Patrón Bridge</p>\n");
        htmlContent.append("</div>\n");
        htmlContent.append("</body>\n</html>");
    }

    @Override
    public String obtenerContenidoGenerado() {
        return htmlContent.toString();
    }

    /**
     * Métodos auxiliares para agregar secciones específicas
     */
    public void agregarTitulo(String titulo, String subtitulo) {
        htmlContent.append("<div class='header'>\n");
        htmlContent.append("<h1>").append(titulo).append("</h1>\n");
        if (subtitulo != null && !subtitulo.isEmpty()) {
            htmlContent.append("<p>").append(subtitulo).append("</p>\n");
        }
        htmlContent.append("</div>\n");
    }

    public void agregarInfoBox(String contenido) {
        htmlContent.append("<div class='info-box'>\n");
        htmlContent.append(contenido);
        htmlContent.append("</div>\n");
    }

    public void agregarBadge(String texto) {
        htmlContent.append("<span class='badge'>").append(texto).append("</span>");
    }

    public void reiniciar() {
        htmlContent = new StringBuilder();
        campoContador = 0;
        inicializarHtml();
    }
}