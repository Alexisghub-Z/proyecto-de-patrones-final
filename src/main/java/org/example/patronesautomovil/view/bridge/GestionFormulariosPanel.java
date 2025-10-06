// src/main/java/org/example/patronesautomovil/view/bridge/GestionFormulariosPanel.java
package org.example.patronesautomovil.view.bridge;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import org.example.patronesautomovil.controller.*;
import org.example.patronesautomovil.database.FormularioDAO;
import org.example.patronesautomovil.model.bridge.*;
import org.example.patronesautomovil.model.factorymethod.Cliente;
import org.example.patronesautomovil.model.Automovil;

import java.sql.SQLException;
import java.util.List;

/**
 * GestionFormulariosPanel - Panel principal para gestión de formularios
 * Implementa el patrón Bridge en la interfaz
 */
public class GestionFormulariosPanel extends BorderPane {
    private FormularioController formularioController;
    private ClienteController clienteController;
    private VehiculoController vehiculoController;

    private FlowPane panelFormularios;
    private ComboBox<String> comboPaisFiltro;
    private TextField txtBusqueda;
    private Label lblTotal;

    public GestionFormulariosPanel(FormularioController formularioController,
                                   ClienteController clienteController,
                                   VehiculoController vehiculoController) {
        this.formularioController = formularioController;
        this.clienteController = clienteController;
        this.vehiculoController = vehiculoController;

        inicializarUI();
        cargarFormularios();
    }

    private void inicializarUI() {
        this.setPadding(new Insets(20));
        this.setStyle("-fx-background-color: #ecf0f1;");

        // Barra superior
        VBox topSection = crearBarraSuperior();
        this.setTop(topSection);

        // Panel central con scroll
        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");

        panelFormularios = new FlowPane();
        panelFormularios.setHgap(20);
        panelFormularios.setVgap(20);
        panelFormularios.setPadding(new Insets(20));
        panelFormularios.setStyle("-fx-background-color: #ecf0f1;");

        scrollPane.setContent(panelFormularios);
        this.setCenter(scrollPane);
    }

    private VBox crearBarraSuperior() {
        VBox topSection = new VBox(15);
        topSection.setPadding(new Insets(0, 0, 20, 0));

        // Título y descripción
        HBox headerBox = new HBox(15);
        headerBox.setAlignment(Pos.CENTER_LEFT);

        VBox titleBox = new VBox(5);
        Label lblTitulo = new Label("Formularios de Matriculación");
        lblTitulo.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Label lblSubtitulo = new Label("Patrón Bridge - Separación de Abstracción e Implementación");
        lblSubtitulo.setStyle("-fx-font-size: 13px; -fx-text-fill: #7f8c8d;");

        titleBox.getChildren().addAll(lblTitulo, lblSubtitulo);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button btnNuevo = new Button("+ Nuevo Formulario");
        btnNuevo.setStyle("-fx-background-color: #3498db; " +
                "-fx-text-fill: white; " +
                "-fx-font-size: 14px; " +
                "-fx-font-weight: bold; " +
                "-fx-padding: 12 25; " +
                "-fx-background-radius: 8; " +
                "-fx-cursor: hand;");
        btnNuevo.setOnMouseEntered(e -> btnNuevo.setOpacity(0.8));
        btnNuevo.setOnMouseExited(e -> btnNuevo.setOpacity(1.0));
        btnNuevo.setOnAction(e -> abrirDialogoNuevoFormulario());

        headerBox.getChildren().addAll(titleBox, spacer, btnNuevo);

        // Barra de filtros
        HBox filtrosBox = crearBarraFiltros();

        topSection.getChildren().addAll(headerBox, filtrosBox);
        return topSection;
    }

    private HBox crearBarraFiltros() {
        HBox filtrosBox = new HBox(15);
        filtrosBox.setAlignment(Pos.CENTER_LEFT);
        filtrosBox.setPadding(new Insets(15));
        filtrosBox.setStyle("-fx-background-color: white; " +
                "-fx-background-radius: 10; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);");

        // Filtro por país
        Label lblPais = new Label("País:");
        lblPais.setStyle("-fx-font-weight: bold; -fx-text-fill: #34495e;");

        comboPaisFiltro = new ComboBox<>();
        comboPaisFiltro.getItems().addAll("Todos", "España", "Portugal", "México");
        comboPaisFiltro.setValue("Todos");
        comboPaisFiltro.setOnAction(e -> aplicarFiltros());
        comboPaisFiltro.setStyle("-fx-font-size: 13px;");

        // Búsqueda
        Label lblBuscar = new Label("Buscar:");
        lblBuscar.setStyle("-fx-font-weight: bold; -fx-text-fill: #34495e;");

        txtBusqueda = new TextField();
        txtBusqueda.setPromptText("Cliente o vehículo...");
        txtBusqueda.setPrefWidth(250);
        txtBusqueda.textProperty().addListener((obs, old, newVal) -> aplicarFiltros());

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Total
        lblTotal = new Label("Total: 0 formularios");
        lblTotal.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d; -fx-font-weight: bold;");

        Button btnRefrescar = new Button("🔄 Refrescar");
        btnRefrescar.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; " +
                "-fx-padding: 8 15; -fx-background-radius: 5; -fx-cursor: hand;");
        btnRefrescar.setOnAction(e -> cargarFormularios());

        filtrosBox.getChildren().addAll(
                lblPais, comboPaisFiltro,
                new Separator(javafx.geometry.Orientation.VERTICAL),
                lblBuscar, txtBusqueda,
                spacer, lblTotal, btnRefrescar
        );

        return filtrosBox;
    }

    private void cargarFormularios() {
        panelFormularios.getChildren().clear();

        try {
            List<FormularioDAO.FormularioInfo> formularios =
                    formularioController.obtenerTodosLosFormularios();

            if (formularios.isEmpty()) {
                mostrarMensajeVacio();
            } else {
                for (FormularioDAO.FormularioInfo info : formularios) {
                    FormularioCard card = new FormularioCard(info, formularioController);
                    card.setOnActualizar(this::cargarFormularios);
                    panelFormularios.getChildren().add(card);
                }
            }

            lblTotal.setText("Total: " + formularios.size() + " formularios");

        } catch (SQLException e) {
            mostrarError("Error al cargar formularios", e.getMessage());
        }
    }

    private void aplicarFiltros() {
        panelFormularios.getChildren().clear();

        try {
            List<FormularioDAO.FormularioInfo> formularios;
            String paisFiltro = comboPaisFiltro.getValue();

            if ("Todos".equals(paisFiltro)) {
                formularios = formularioController.obtenerTodosLosFormularios();
            } else {
                formularios = formularioController.buscarPorPais(paisFiltro);
            }

            // Filtro por búsqueda
            String busqueda = txtBusqueda.getText().toLowerCase().trim();
            if (!busqueda.isEmpty()) {
                formularios = formularios.stream()
                        .filter(f -> f.clienteNombre.toLowerCase().contains(busqueda) ||
                                f.vehiculoInfo.toLowerCase().contains(busqueda))
                        .toList();
            }

            if (formularios.isEmpty()) {
                mostrarMensajeVacio();
            } else {
                for (FormularioDAO.FormularioInfo info : formularios) {
                    FormularioCard card = new FormularioCard(info, formularioController);
                    card.setOnActualizar(this::cargarFormularios);
                    panelFormularios.getChildren().add(card);
                }
            }

            lblTotal.setText("Total: " + formularios.size() + " formularios");

        } catch (SQLException e) {
            mostrarError("Error al filtrar", e.getMessage());
        }
    }

    private void mostrarMensajeVacio() {
        VBox emptyBox = new VBox(20);
        emptyBox.setAlignment(Pos.CENTER);
        emptyBox.setPrefSize(800, 400);
        emptyBox.setStyle("-fx-background-color: white; " +
                "-fx-background-radius: 15; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);");

        Label icono = new Label("📋");
        icono.setStyle("-fx-font-size: 80px;");

        Label mensaje = new Label("No hay formularios registrados");
        mensaje.setStyle("-fx-font-size: 20px; -fx-text-fill: #7f8c8d; -fx-font-weight: bold;");

        Label submensaje = new Label("Haz clic en 'Nuevo Formulario' para crear uno");
        submensaje.setStyle("-fx-font-size: 14px; -fx-text-fill: #95a5a6;");

        emptyBox.getChildren().addAll(icono, mensaje, submensaje);
        panelFormularios.getChildren().add(emptyBox);
    }

    private void abrirDialogoNuevoFormulario() {
        try {
            CrearFormularioDialog dialogo = new CrearFormularioDialog(
                    formularioController, clienteController, vehiculoController
            );
            dialogo.showAndWait().ifPresent(resultado -> {
                if (resultado) {
                    cargarFormularios();
                    mostrarExito("Formulario creado y guardado correctamente");
                }
            });
        } catch (SQLException e) {
            mostrarError("Error", "No se pudo abrir el diálogo: " + e.getMessage());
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

    /**
     * Clase interna: FormularioCard - Tarjeta visual de formulario
     */
    private static class FormularioCard extends VBox {
        private FormularioDAO.FormularioInfo info;
        private FormularioController controller;
        private Runnable onActualizar;

        public FormularioCard(FormularioDAO.FormularioInfo info, FormularioController controller) {
            this.info = info;
            this.controller = controller;
            inicializarCard();
        }

        private void inicializarCard() {
            this.setPrefSize(380, 220);
            this.setMaxSize(380, 220);
            this.setStyle("-fx-background-color: white; " +
                    "-fx-background-radius: 12; " +
                    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 12, 0, 0, 4); " +
                    "-fx-cursor: hand;");
            this.setPadding(new Insets(20));
            this.setSpacing(12);

            // Hover effect
            this.setOnMouseEntered(e -> this.setStyle(this.getStyle() +
                    "-fx-translate-y: -5; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 15, 0, 0, 8);"));
            this.setOnMouseExited(e -> this.setStyle(this.getStyle().replace(
                    "-fx-translate-y: -5; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 15, 0, 0, 8);",
                    "")));

            // Header con país
            HBox header = new HBox(10);
            header.setAlignment(Pos.CENTER_LEFT);

            Label iconoPais = new Label(obtenerIconoPais());
            iconoPais.setStyle("-fx-font-size: 24px;");

            Label lblPais = new Label(info.pais);
            lblPais.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

            Region spacer = new Region();
            HBox.setHgrow(spacer, Priority.ALWAYS);

            Label badgeImpl = new Label(info.tipoImplementacion);
            badgeImpl.setStyle("-fx-background-color: " +
                    ("HTML".equals(info.tipoImplementacion) ? "#e74c3c" : "#9b59b6") + "; " +
                    "-fx-text-fill: white; -fx-padding: 4 10; -fx-background-radius: 10; " +
                    "-fx-font-size: 11px; -fx-font-weight: bold;");

            header.getChildren().addAll(iconoPais, lblPais, spacer, badgeImpl);

            // Info del trámite
            Label lblTramite = new Label(info.tipoTramite.getIcono() + " " +
                    info.tipoTramite.getDescripcion());
            lblTramite.setStyle("-fx-font-size: 13px; -fx-text-fill: #34495e; -fx-font-weight: 600;");

            // Cliente y vehículo
            Label lblCliente = new Label("👤 " + info.clienteNombre);
            lblCliente.setStyle("-fx-font-size: 12px; -fx-text-fill: #7f8c8d;");

            Label lblVehiculo = new Label("🚗 " + info.vehiculoInfo);
            lblVehiculo.setStyle("-fx-font-size: 12px; -fx-text-fill: #7f8c8d;");

            // Matrícula y uso
            HBox detallesBox = new HBox(15);
            Label lblMatricula = new Label("📋 " + info.matriculaAnterior);
            lblMatricula.setStyle("-fx-font-size: 11px; -fx-text-fill: #95a5a6; " +
                    "-fx-background-color: #ecf0f1; -fx-padding: 4 8; -fx-background-radius: 5;");

            Label lblUso = new Label(info.usoVehiculo.getIcono() + " " + info.usoVehiculo.getDescripcion());
            lblUso.setStyle("-fx-font-size: 11px; -fx-text-fill: #95a5a6; " +
                    "-fx-background-color: #ecf0f1; -fx-padding: 4 8; -fx-background-radius: 5;");

            detallesBox.getChildren().addAll(lblMatricula, lblUso);

            // Fecha
            Label lblFecha = new Label("📅 " + info.fechaSolicitud.format(
                    java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            lblFecha.setStyle("-fx-font-size: 11px; -fx-text-fill: #bdc3c7;");

            // Botones
            HBox botonesBox = new HBox(10);
            botonesBox.setAlignment(Pos.CENTER);

            Button btnVer = new Button("👁 Ver");
            estilizarBoton(btnVer, "#3498db");
            btnVer.setOnAction(e -> verDetalles());

            Button btnDescargar = new Button("💾 Descargar");
            estilizarBoton(btnDescargar, "#27ae60");
            btnDescargar.setOnAction(e -> descargarFormulario());

            Button btnEliminar = new Button("🗑");
            estilizarBoton(btnEliminar, "#e74c3c");
            btnEliminar.setOnAction(e -> eliminarFormulario());

            botonesBox.getChildren().addAll(btnVer, btnDescargar, btnEliminar);

            this.getChildren().addAll(header, new Separator(), lblTramite, lblCliente,
                    lblVehiculo, detallesBox, lblFecha, botonesBox);
        }

        private String obtenerIconoPais() {
            return switch (info.pais) {
                case "España" -> "🇪🇸";
                case "Portugal" -> "🇵🇹";
                case "México" -> "🇲🇽";
                default -> "🌍";
            };
        }

        private void estilizarBoton(Button btn, String color) {
            btn.setStyle(String.format("-fx-background-color: %s; -fx-text-fill: white; " +
                    "-fx-padding: 8 15; -fx-background-radius: 6; -fx-cursor: hand; " +
                    "-fx-font-size: 12px; -fx-font-weight: bold;", color));
            btn.setOnMouseEntered(e -> btn.setOpacity(0.8));
            btn.setOnMouseExited(e -> btn.setOpacity(1.0));
        }

        private void verDetalles() {
            try {
                FormularioDAO.FormularioCompleto completo =
                        controller.obtenerFormularioPorId(info.id);
                if (completo != null) {
                    VisualizarFormularioDialog dialogo =
                            new VisualizarFormularioDialog(completo);
                    dialogo.showAndWait();
                }
            } catch (SQLException e) {
                mostrarError("Error", "No se pudo cargar el formulario: " + e.getMessage());
            }
        }

        private void descargarFormulario() {
            try {
                FormularioDAO.FormularioCompleto completo =
                        controller.obtenerFormularioPorId(info.id);
                if (completo != null) {
                    javafx.stage.FileChooser fileChooser = new javafx.stage.FileChooser();
                    fileChooser.setTitle("Guardar Formulario");
                    fileChooser.setInitialFileName("formulario_" + info.pais + "_" +
                            info.matriculaAnterior.replace("-", "") + ".html");
                    fileChooser.getExtensionFilters().add(
                            new javafx.stage.FileChooser.ExtensionFilter("HTML", "*.html"));

                    java.io.File file = fileChooser.showSaveDialog(this.getScene().getWindow());
                    if (file != null) {
                        java.nio.file.Files.writeString(file.toPath(),
                                completo.contenidoGenerado);
                        mostrarExito("Formulario guardado en:\n" + file.getAbsolutePath());
                    }
                }
            } catch (Exception e) {
                mostrarError("Error", "No se pudo descargar: " + e.getMessage());
            }
        }

        private void eliminarFormulario() {
            Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
            confirmacion.setTitle("Confirmar Eliminación");
            confirmacion.setHeaderText("¿Eliminar este formulario?");
            confirmacion.setContentText("Esta acción no se puede deshacer");

            confirmacion.showAndWait().ifPresent(response -> {
                if (response == ButtonType.OK) {
                    try {
                        if (controller.eliminarFormulario(info.id)) {
                            mostrarExito("Formulario eliminado");
                            if (onActualizar != null) onActualizar.run();
                        }
                    } catch (SQLException e) {
                        mostrarError("Error", "No se pudo eliminar: " + e.getMessage());
                    }
                }
            });
        }

        private void mostrarExito(String mensaje) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText(mensaje);
            alert.showAndWait();
        }

        private void mostrarError(String titulo, String mensaje) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle(titulo);
            alert.setContentText(mensaje);
            alert.showAndWait();
        }

        public void setOnActualizar(Runnable onActualizar) {
            this.onActualizar = onActualizar;
        }
    }
}