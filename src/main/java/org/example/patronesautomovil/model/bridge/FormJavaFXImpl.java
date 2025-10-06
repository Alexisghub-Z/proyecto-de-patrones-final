// src/main/java/org/example/patronesautomovil/model/bridge/FormJavaFXImpl.java
package org.example.patronesautomovil.model.bridge;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import java.util.ArrayList;
import java.util.List;

/**
 * FormJavaFXImpl - Implementación concreta que genera formularios con componentes JavaFX
 */
public class FormJavaFXImpl implements FormularioImpl {
    private VBox contenedor;
    private List<TextField> camposDeTexto;
    private TextField ultimoCampo;
    private StringBuilder representacionTexto;

    public FormJavaFXImpl() {
        this.contenedor = new VBox(15);
        this.contenedor.setPadding(new Insets(20));
        this.contenedor.setStyle("-fx-background-color: white; " +
                "-fx-background-radius: 10; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);");
        this.camposDeTexto = new ArrayList<>();
        this.representacionTexto = new StringBuilder();
    }

    @Override
    public void dibujaTexto(String texto) {
        Label label = new Label(texto);
        label.setStyle("-fx-font-size: 14px; " +
                "-fx-font-weight: 600; " +
                "-fx-text-fill: #34495e; " +
                "-fx-padding: 5 0 5 0;");
        contenedor.getChildren().add(label);

        representacionTexto.append(texto).append("\n");
    }

    @Override
    public String administraZonaIndicada() {
        TextField textField = new TextField();
        textField.setPromptText("Ingrese el valor");
        textField.setStyle("-fx-font-size: 14px; " +
                "-fx-padding: 10; " +
                "-fx-border-color: #bdc3c7; " +
                "-fx-border-radius: 5; " +
                "-fx-background-radius: 5;");

        // Efecto focus
        textField.focusedProperty().addListener((obs, wasFocused, isNowFocused) -> {
            if (isNowFocused) {
                textField.setStyle(textField.getStyle() +
                        "-fx-border-color: #3498db; -fx-border-width: 2;");
            } else {
                textField.setStyle(textField.getStyle().replace(
                        "-fx-border-color: #3498db; -fx-border-width: 2;",
                        "-fx-border-color: #bdc3c7;"));
            }
        });

        contenedor.getChildren().add(textField);
        camposDeTexto.add(textField);
        ultimoCampo = textField;

        representacionTexto.append("[Campo de texto]\n");

        return ""; // JavaFX no retorna string inmediatamente
    }

    @Override
    public void muestraFormularioCompleto(String contenido) {
        // Para JavaFX, el contenedor ya está construido y listo para mostrarse
        // Este método no necesita hacer nada adicional
    }

    @Override
    public String obtenerContenidoGenerado() {
        StringBuilder contenido = new StringBuilder();
        contenido.append("=== FORMULARIO JAVAFX ===\n\n");
        contenido.append(representacionTexto.toString());
        contenido.append("\n--- Valores ingresados ---\n");

        for (int i = 0; i < camposDeTexto.size(); i++) {
            TextField campo = camposDeTexto.get(i);
            String valor = campo.getText();
            if (valor != null && !valor.isEmpty()) {
                contenido.append("Campo ").append(i + 1).append(": ")
                        .append(valor).append("\n");
            }
        }

        return contenido.toString();
    }

    /**
     * Obtiene el contenedor VBox con todos los componentes
     */
    public VBox getContenedor() {
        return contenedor;
    }

    /**
     * Obtiene el valor del último campo agregado
     */
    public String getUltimoCampoValor() {
        return ultimoCampo != null ? ultimoCampo.getText() : "";
    }

    /**
     * Obtiene todos los campos de texto
     */
    public List<TextField> getCamposDeTexto() {
        return camposDeTexto;
    }

    /**
     * Valida que todos los campos tengan contenido
     */
    public boolean validarCamposCompletos() {
        for (TextField campo : camposDeTexto) {
            if (campo.getText() == null || campo.getText().trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Limpia todos los campos
     */
    public void limpiarCampos() {
        for (TextField campo : camposDeTexto) {
            campo.clear();
        }
    }

    /**
     * Aplica estilos de error a un campo específico
     */
    public void marcarCampoComoError(int indice, String mensaje) {
        if (indice >= 0 && indice < camposDeTexto.size()) {
            TextField campo = camposDeTexto.get(indice);
            campo.setStyle(campo.getStyle() +
                    "-fx-border-color: #e74c3c; -fx-border-width: 2;");
            campo.setPromptText(mensaje);
        }
    }

    /**
     * Reinicia la implementación
     */
    public void reiniciar() {
        contenedor.getChildren().clear();
        camposDeTexto.clear();
        ultimoCampo = null;
        representacionTexto = new StringBuilder();
    }
}