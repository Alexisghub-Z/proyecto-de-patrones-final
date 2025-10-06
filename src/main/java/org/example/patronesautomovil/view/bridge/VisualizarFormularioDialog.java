// src/main/java/org/example/patronesautomovil/view/bridge/VisualizarFormularioDialog.java
package org.example.patronesautomovil.view.bridge;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.web.WebView;
import org.example.patronesautomovil.database.FormularioDAO;
import org.example.patronesautomovil.model.bridge.FormJavaFXImpl;
import org.example.patronesautomovil.model.bridge.FormularioImpl;

import java.io.File;
import java.nio.file.Files;

/**
 * VisualizarFormularioDialog - Muestra el preview del formulario generado
 * Permite descargar el HTML generado
 */
public class VisualizarFormularioDialog extends Dialog<Void> {
    private FormularioDAO.FormularioCompleto formulario;
    private WebView webView;

    public VisualizarFormularioDialog(FormularioDAO.FormularioCompleto formulario) {
        this.formulario = formulario;
        inicializarUI();
    }

    private void inicializarUI() {
        setTitle("Vista Previa del Formulario");
        setHeaderText("Formulario de Matriculación - " + formulario.info.pais);

        VBox content = new VBox(15);
        content.setPrefSize(900, 700);
        content.setPadding(new Insets(20));

        // Información del formulario
        VBox infoBox = crearInfoBox();

        // Vista previa
        VBox previewBox = crearPreviewBox();

        // Botones de acción
        HBox botonesBox = crearBotonesAccion();

        content.getChildren().addAll(infoBox, previewBox, botonesBox);

        getDialogPane().setContent(content);
        getDialogPane().getButtonTypes().add(ButtonType.CLOSE);
    }

    private VBox crearInfoBox() {
        VBox infoBox = new VBox(8);
        infoBox.setStyle("-fx-background-color: #ecf0f1; -fx-padding: 15; -fx-background-radius: 8;");

        HBox headerBox = new HBox(15);
        headerBox.setAlignment(Pos.CENTER_LEFT);

        Label iconoPais = new Label(obtenerIconoPais());
        iconoPais.setStyle("-fx-font-size: 32px;");

        VBox datosBox = new VBox(5);
        Label lblPais = new Label(formulario.info.pais + " - " + formulario.info.tipoTramite.getDescripcion());
        lblPais.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Label lblCliente = new Label("Cliente: " + formulario.info.clienteNombre);
        lblCliente.setStyle("-fx-font-size: 13px; -fx-text-fill: #34495e;");

        Label lblVehiculo = new Label("Vehículo: " + formulario.info.vehiculoInfo);
        lblVehiculo.setStyle("-fx-font-size: 13px; -fx-text-fill: #34495e;");

        datosBox.getChildren().addAll(lblPais, lblCliente, lblVehiculo);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        VBox badgesBox = new VBox(5);
        badgesBox.setAlignment(Pos.CENTER_RIGHT);

        Label badgeImpl = new Label(formulario.info.tipoImplementacion);
        badgeImpl.setStyle("-fx-background-color: " +
                ("HTML".equals(formulario.info.tipoImplementacion) ? "#e74c3c" : "#9b59b6") + "; " +
                "-fx-text-fill: white; -fx-padding: 5 12; -fx-background-radius: 12; " +
                "-fx-font-size: 12px; -fx-font-weight: bold;");

        Label badgeUso = new Label(formulario.info.usoVehiculo.getIcono() + " " +
                formulario.info.usoVehiculo.getDescripcion());
        badgeUso.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; " +
                "-fx-padding: 5 12; -fx-background-radius: 12; -fx-font-size: 11px;");

        badgesBox.getChildren().addAll(badgeImpl, badgeUso);

        headerBox.getChildren().addAll(iconoPais, datosBox, spacer, badgesBox);

        // Detalles adicionales
        HBox detallesBox = new HBox(20);
        detallesBox.setPadding(new Insets(10, 0, 0, 0));

        Label lblMatricula = new Label("Matrícula: " + formulario.info.matriculaAnterior);
        lblMatricula.setStyle("-fx-font-size: 12px; -fx-text-fill: #7f8c8d;");

        Label lblId = new Label("ID: " + formulario.info.identificacion);
        lblId.setStyle("-fx-font-size: 12px; -fx-text-fill: #7f8c8d;");

        Label lblFecha = new Label("Fecha: " + formulario.info.fechaSolicitud.format(
                java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        lblFecha.setStyle("-fx-font-size: 12px; -fx-text-fill: #7f8c8d;");

        detallesBox.getChildren().addAll(lblMatricula, new Separator(javafx.geometry.Orientation.VERTICAL),
                lblId, new Separator(javafx.geometry.Orientation.VERTICAL), lblFecha);

        infoBox.getChildren().addAll(headerBox, new Separator(), detallesBox);
        return infoBox;
    }

    private VBox crearPreviewBox() {
        VBox previewBox = new VBox(10);
        VBox.setVgrow(previewBox, Priority.ALWAYS);

        Label lblTitulo = new Label("Vista Previa del Documento:");
        lblTitulo.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        // WebView para mostrar HTML
        if ("HTML".equals(formulario.info.tipoImplementacion)) {
            webView = new WebView();
            webView.getEngine().loadContent(formulario.contenidoGenerado);
            webView.setPrefHeight(450);
            webView.setStyle("-fx-border-color: #bdc3c7; -fx-border-width: 1; -fx-border-radius: 5;");
            VBox.setVgrow(webView, Priority.ALWAYS);
            previewBox.getChildren().addAll(lblTitulo, webView);

        } else {
            // Para JavaFX, mostrar formulario interactivo real
            Label avisoInteractivo = new Label("📝 Formulario Interactivo JavaFX");
            avisoInteractivo.setStyle("-fx-font-size: 13px; -fx-text-fill: #9b59b6; " +
                    "-fx-font-weight: bold; -fx-padding: 10; -fx-background-color: #f3e5f5; " +
                    "-fx-background-radius: 5;");

            // Crear formulario JavaFX interactivo
            VBox formularioInteractivo = crearFormularioJavaFXInteractivo();

            ScrollPane scrollFormulario = new ScrollPane(formularioInteractivo);
            scrollFormulario.setFitToWidth(true);
            scrollFormulario.setPrefHeight(450);
            scrollFormulario.setStyle("-fx-background-color: white; -fx-border-color: #bdc3c7; " +
                    "-fx-border-width: 1; -fx-border-radius: 5;");
            VBox.setVgrow(scrollFormulario, Priority.ALWAYS);

            previewBox.getChildren().addAll(lblTitulo, avisoInteractivo, scrollFormulario);
        }

        return previewBox;
    }



    private VBox crearFormularioJavaFXInteractivo() {
        VBox form = new VBox(20);
        form.setPadding(new Insets(30));
        form.setStyle("-fx-background-color: white;");

        // Título
        Label titulo = new Label("SOLICITUD DE MATRICULACIÓN");
        titulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        // Información del país
        HBox paisBox = new HBox(10);
        paisBox.setAlignment(Pos.CENTER_LEFT);
        Label lblPais = new Label("País:");
        lblPais.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        Label valPais = new Label(formulario.info.pais);
        valPais.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d;");
        paisBox.getChildren().addAll(lblPais, valPais);

        // Tipo de trámite
        HBox tramiteBox = new HBox(10);
        tramiteBox.setAlignment(Pos.CENTER_LEFT);
        Label lblTramite = new Label("Tipo de trámite:");
        lblTramite.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        Label valTramite = new Label(formulario.info.tipoTramite.getDescripcion());
        valTramite.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d;");
        tramiteBox.getChildren().addAll(lblTramite, valTramite);

        // Uso del vehículo
        HBox usoBox = new HBox(10);
        usoBox.setAlignment(Pos.CENTER_LEFT);
        Label lblUso = new Label("Uso del vehículo:");
        lblUso.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        Label valUso = new Label(formulario.info.usoVehiculo.getDescripcion());
        valUso.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d;");
        usoBox.getChildren().addAll(lblUso, valUso);

        Separator sep1 = new Separator();

        // Sección: Datos del propietario
        Label seccionPropietario = new Label("DATOS DEL PROPIETARIO");
        seccionPropietario.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; " +
                "-fx-text-fill: #2c3e50; -fx-padding: 10 0 0 0;");

        VBox propietarioBox = new VBox(12);
        propietarioBox.setPadding(new Insets(10, 0, 0, 20));

        // Nombre (readonly)
        Label lblNombre = new Label("Nombre completo:");
        lblNombre.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;");
        TextField txtNombre = new TextField(formulario.info.clienteNombre);
        txtNombre.setEditable(false);
        txtNombre.setStyle("-fx-background-color: #ecf0f1; -fx-opacity: 1.0;");

        // Identificación (editable para demostrar interactividad)
        Label lblId = new Label(obtenerNombreIdentificacion() + ":");
        lblId.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;");
        TextField txtId = new TextField(formulario.info.identificacion);
        txtId.setPromptText("Ingrese " + obtenerNombreIdentificacion());
        txtId.setStyle("-fx-font-size: 13px; -fx-padding: 10;");

        // Validación en tiempo real
        txtId.textProperty().addListener((obs, old, newVal) -> {
            if (validarIdentificacion(newVal)) {
                txtId.setStyle("-fx-border-color: #27ae60; -fx-border-width: 2; " +
                        "-fx-font-size: 13px; -fx-padding: 10;");
            } else {
                txtId.setStyle("-fx-border-color: #e74c3c; -fx-border-width: 2; " +
                        "-fx-font-size: 13px; -fx-padding: 10;");
            }
        });

        propietarioBox.getChildren().addAll(lblNombre, txtNombre, lblId, txtId);

        Separator sep2 = new Separator();

        // Sección: Datos del vehículo
        Label seccionVehiculo = new Label("DATOS DEL VEHÍCULO");
        seccionVehiculo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; " +
                "-fx-text-fill: #2c3e50; -fx-padding: 10 0 0 0;");

        VBox vehiculoBox = new VBox(12);
        vehiculoBox.setPadding(new Insets(10, 0, 0, 20));

        // Vehículo (readonly)
        Label lblVehiculo = new Label("Vehículo:");
        lblVehiculo.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;");
        TextField txtVehiculo = new TextField(formulario.info.vehiculoInfo);
        txtVehiculo.setEditable(false);
        txtVehiculo.setStyle("-fx-background-color: #ecf0f1; -fx-opacity: 1.0;");

        // Matrícula (editable)
        Label lblMatricula = new Label("Matrícula anterior:");
        lblMatricula.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;");
        TextField txtMatricula = new TextField(formulario.info.matriculaAnterior);
        txtMatricula.setPromptText("Formato: " + obtenerFormatoMatricula());
        txtMatricula.setStyle("-fx-font-size: 13px; -fx-padding: 10;");

        // Validación en tiempo real
        txtMatricula.textProperty().addListener((obs, old, newVal) -> {
            if (validarMatricula(newVal)) {
                txtMatricula.setStyle("-fx-border-color: #27ae60; -fx-border-width: 2; " +
                        "-fx-font-size: 13px; -fx-padding: 10;");
            } else {
                txtMatricula.setStyle("-fx-border-color: #e74c3c; -fx-border-width: 2; " +
                        "-fx-font-size: 13px; -fx-padding: 10;");
            }
        });

        vehiculoBox.getChildren().addAll(lblVehiculo, txtVehiculo, lblMatricula, txtMatricula);

        // Nota interactiva
        Label notaInteractiva = new Label("💡 Los campos resaltados son editables. " +
                "Cambia los valores para ver la validación en tiempo real.");
        notaInteractiva.setWrapText(true);
        notaInteractiva.setStyle("-fx-font-size: 12px; -fx-text-fill: #7f8c8d; " +
                "-fx-padding: 15; -fx-background-color: #fff3cd; -fx-background-radius: 5;");

        form.getChildren().addAll(
                titulo,
                new Separator(),
                paisBox, tramiteBox, usoBox,
                sep1,
                seccionPropietario, propietarioBox,
                sep2,
                seccionVehiculo, vehiculoBox,
                notaInteractiva
        );

        return form;
    }


    private String obtenerNombreIdentificacion() {
        return switch (formulario.info.pais) {
            case "España" -> "DNI";
            case "Portugal" -> "NIF";
            case "México" -> "RFC";
            default -> "Identificación";
        };
    }

    private String obtenerFormatoMatricula() {
        return switch (formulario.info.pais) {
            case "España" -> "1234-ABC";
            case "Portugal" -> "AA-12-34";
            case "México" -> "ABC-123-A";
            default -> "";
        };
    }

    private boolean validarIdentificacion(String id) {
        if (id == null || id.trim().isEmpty()) return false;

        return switch (formulario.info.pais) {
            case "España" -> id.matches("\\d{8}-[A-Z]");
            case "Portugal" -> id.matches("\\d{9}");
            case "México" -> id.matches("[A-Z]{4}\\d{6}[A-Z0-9]{3}");
            default -> false;
        };
    }

    private boolean validarMatricula(String matricula) {
        if (matricula == null || matricula.trim().isEmpty()) return false;

        String mat = matricula.toUpperCase();
        return switch (formulario.info.pais) {
            case "España" -> mat.matches("\\d{4}-[A-Z]{3}") || mat.matches("[A-Z]{1,2}-\\d{4}-[A-Z]{2}");
            case "Portugal" -> mat.matches("[A-Z]{2}-\\d{2}-\\d{2}");
            case "México" -> mat.matches("[A-Z]{3}-\\d{2,3}-[A-Z0-9]{1,2}");
            default -> false;
        };
    }


    private HBox crearBotonesAccion() {
        HBox botonesBox = new HBox(15);
        botonesBox.setAlignment(Pos.CENTER);

        Button btnDescargarHtml = new Button("💾 Descargar HTML");
        btnDescargarHtml.setDisable("JAVAFX".equals(formulario.info.tipoImplementacion));

        if ("JAVAFX".equals(formulario.info.tipoImplementacion)) {
            btnDescargarHtml.setTooltip(new Tooltip(
                    "Los formularios JavaFX no se pueden descargar como HTML"));
        }

        btnDescargarHtml.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; " +
                "-fx-font-size: 14px; -fx-font-weight: bold; -fx-padding: 10 20; " +
                "-fx-background-radius: 8; -fx-cursor: hand;");
        btnDescargarHtml.setOnMouseEntered(e -> btnDescargarHtml.setOpacity(0.8));
        btnDescargarHtml.setOnMouseExited(e -> btnDescargarHtml.setOpacity(1.0));
        btnDescargarHtml.setOnAction(e -> descargarHtml());

        Button btnImprimir = new Button("🖨️ Imprimir");
        btnImprimir.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; " +
                "-fx-font-size: 14px; -fx-font-weight: bold; -fx-padding: 10 20; " +
                "-fx-background-radius: 8; -fx-cursor: hand;");
        btnImprimir.setOnMouseEntered(e -> btnImprimir.setOpacity(0.8));
        btnImprimir.setOnMouseExited(e -> btnImprimir.setOpacity(1.0));
        btnImprimir.setOnAction(e -> imprimir());

        botonesBox.getChildren().addAll(btnDescargarHtml, btnImprimir);
        return botonesBox;
    }

    private String obtenerIconoPais() {
        return switch (formulario.info.pais) {
            case "España" -> "🇪🇸";
            case "Portugal" -> "🇵🇹";
            case "México" -> "🇲🇽";
            default -> "🌍";
        };
    }

    private void descargarHtml() {
        try {
            javafx.stage.FileChooser fileChooser = new javafx.stage.FileChooser();
            fileChooser.setTitle("Guardar Formulario");

            String nombreArchivo = String.format("formulario_%s_%s_%s.html",
                    formulario.info.pais.toLowerCase(),
                    formulario.info.matriculaAnterior.replace("-", ""),
                    formulario.info.fechaSolicitud.format(
                            java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd"))
            );

            fileChooser.setInitialFileName(nombreArchivo);
            fileChooser.getExtensionFilters().add(
                    new javafx.stage.FileChooser.ExtensionFilter("HTML Files", "*.html"));

            File file = fileChooser.showSaveDialog(getDialogPane().getScene().getWindow());

            if (file != null) {
                Files.writeString(file.toPath(), formulario.contenidoGenerado);
                mostrarExito("Formulario guardado correctamente en:\n" + file.getAbsolutePath());
            }
        } catch (Exception e) {
            mostrarError("Error al guardar", "No se pudo guardar el archivo: " + e.getMessage());
        }
    }

    private void imprimir() {
        if (webView != null) {
            javafx.print.PrinterJob job = javafx.print.PrinterJob.createPrinterJob();
            if (job != null) {
                boolean proceed = job.showPrintDialog(getDialogPane().getScene().getWindow());
                if (proceed) {
                    webView.getEngine().print(job);
                    job.endJob();
                    mostrarExito("Documento enviado a la impresora");
                }
            } else {
                mostrarError("Error", "No se encontró ninguna impresora disponible");
            }
        } else {
            mostrarInfo("Información",
                    "La función de impresión solo está disponible para formularios HTML");
        }
    }

    private void mostrarExito(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Éxito");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void mostrarError(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void mostrarInfo(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}