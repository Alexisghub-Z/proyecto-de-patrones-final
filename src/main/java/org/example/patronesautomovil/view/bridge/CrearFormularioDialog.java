// src/mainva
package org.example.patronesautomovil.view.bridge;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import org.example.patronesautomovil.controller.*;
import org.example.patronesautomovil.model.bridge.*;
import org.example.patronesautomovil.model.factorymethod.Cliente;
import org.example.patronesautomovil.model.Automovil;
import org.example.patronesautomovil.database.*;
import java.sql.SQLException;
import java.util.List;

/**
 * CrearFormularioDialog - Diálogo para crear un nuevo formulario de matriculación
 * Demuestra el patrón Bridge: el usuario elige país (abstracción) e implementación
 */
public class CrearFormularioDialog extends Dialog<Boolean> {
    private FormularioController formularioController;
    private ClienteController clienteController;
    private VehiculoController vehiculoController;

    // Controles del formulario
    private ComboBox<ClienteWrapper> comboCliente;
    private ComboBox<VehiculoWrapper> comboVehiculo;
    private ToggleGroup grupoPais;
    private RadioButton rbEspana, rbPortugal, rbMexico;
    private TextField txtMatricula;
    private TextField txtIdentificacion;
    private ComboBox<TipoTramite> comboTramite;
    private ComboBox<UsoVehiculo> comboUso;
    private ToggleGroup grupoImplementacion;
    private RadioButton rbHtml, rbJavaFX;
    private Label lblFormatoMatricula;
    private Label lblFormatoIdentificacion;
    private Label lblNombreIdentificacion;
    private Button btnGenerar;

    public CrearFormularioDialog(FormularioController formularioController,
                                 ClienteController clienteController,
                                 VehiculoController vehiculoController) throws SQLException {
        this.formularioController = formularioController;
        this.clienteController = clienteController;
        this.vehiculoController = vehiculoController;

        inicializarUI();
        cargarDatos();
    }

    private void inicializarUI() {
        setTitle("Nuevo Formulario de Matriculación");
        setHeaderText("Patrón Bridge - Seleccione país e implementación");

        // Contenedor principal
        VBox content = new VBox(20);
        content.setPadding(new Insets(25));
        content.setPrefWidth(700);

        // Sección 1: Selección de País (ABSTRACCIÓN del Bridge)
        VBox seccionPais = crearSeccionPais();

        // Sección 2: Datos del formulario
        GridPane gridDatos = crearGridDatos();

        // Sección 3: Implementación (IMPLEMENTACIÓN del Bridge)
        VBox seccionImplementacion = crearSeccionImplementacion();

        // Botón generar con preview
        btnGenerar = new Button("Generar y Vista Previa");
        btnGenerar.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; " +
                "-fx-font-size: 15px; -fx-font-weight: bold; -fx-padding: 12 30; " +
                "-fx-background-radius: 8; -fx-cursor: hand;");
        btnGenerar.setMaxWidth(Double.MAX_VALUE);
        btnGenerar.setOnAction(e -> generarYMostrarPreview());

        content.getChildren().addAll(
                seccionPais,
                new Separator(),
                gridDatos,
                new Separator(),
                seccionImplementacion,
                btnGenerar
        );

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");

        getDialogPane().setContent(scrollPane);
        getDialogPane().getButtonTypes().addAll(ButtonType.CLOSE);

        // Listener para cambio de país
        grupoPais.selectedToggleProperty().addListener((obs, old, newVal) -> {
            if (newVal != null) {
                actualizarFormatosSegunPais();
            }
        });
    }

    private VBox crearSeccionPais() {
        VBox seccion = new VBox(12);
        seccion.setStyle("-fx-background-color: #ecf0f1; -fx-padding: 15; -fx-background-radius: 8;");

        Label titulo = new Label("1. Seleccione el País (Abstracción)");
        titulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Label subtitulo = new Label("Cada país tiene sus propias validaciones y formatos");
        subtitulo.setStyle("-fx-font-size: 12px; -fx-text-fill: #7f8c8d;");

        HBox paisesBox = new HBox(20);
        paisesBox.setAlignment(Pos.CENTER);

        grupoPais = new ToggleGroup();

        rbEspana = crearRadioButtonPais("España", "🇪🇸", grupoPais);
        rbPortugal = crearRadioButtonPais("Portugal", "🇵🇹", grupoPais);
        rbMexico = crearRadioButtonPais("México", "🇲🇽", grupoPais);

        rbEspana.setSelected(true);

        paisesBox.getChildren().addAll(rbEspana, rbPortugal, rbMexico);

        seccion.getChildren().addAll(titulo, subtitulo, paisesBox);
        return seccion;
    }

    private RadioButton crearRadioButtonPais(String texto, String icono, ToggleGroup grupo) {
        VBox container = new VBox(5);
        container.setAlignment(Pos.CENTER);
        container.setStyle("-fx-background-color: white; -fx-padding: 15; " +
                "-fx-background-radius: 8; -fx-cursor: hand;");

        Label lblIcono = new Label(icono);
        lblIcono.setStyle("-fx-font-size: 32px;");

        RadioButton rb = new RadioButton(texto);
        rb.setToggleGroup(grupo);
        rb.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        container.getChildren().addAll(lblIcono, rb);

        // Efecto hover
        container.setOnMouseEntered(e ->
                container.setStyle(container.getStyle() + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 8, 0, 0, 2);"));
        container.setOnMouseExited(e ->
                container.setStyle(container.getStyle().replace("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 8, 0, 0, 2);", "")));
        container.setOnMouseClicked(e -> rb.setSelected(true));

        return rb;
    }

    private GridPane crearGridDatos() {
        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setPadding(new Insets(10));

        Label titulo = new Label("2. Datos del Formulario");
        titulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        grid.add(titulo, 0, 0, 2, 1);

        // Cliente
        Label lblCliente = new Label("Cliente:");
        estilizarLabel(lblCliente);
        comboCliente = new ComboBox<>();
        comboCliente.setMaxWidth(Double.MAX_VALUE);
        comboCliente.setPromptText("Seleccione un cliente");
        grid.add(lblCliente, 0, 1);
        grid.add(comboCliente, 1, 1);

        // Vehículo
        Label lblVehiculo = new Label("Vehículo:");
        estilizarLabel(lblVehiculo);
        comboVehiculo = new ComboBox<>();
        comboVehiculo.setMaxWidth(Double.MAX_VALUE);
        comboVehiculo.setPromptText("Seleccione un vehículo");
        grid.add(lblVehiculo, 0, 2);
        grid.add(comboVehiculo, 1, 2);

        // Matrícula anterior
        Label lblMatricula = new Label("Matrícula Anterior:");
        estilizarLabel(lblMatricula);
        txtMatricula = new TextField();
        txtMatricula.setPromptText("Ingrese la matrícula");
        lblFormatoMatricula = new Label();
        lblFormatoMatricula.setStyle("-fx-font-size: 11px; -fx-text-fill: #95a5a6;");
        VBox boxMatricula = new VBox(5, txtMatricula, lblFormatoMatricula);
        grid.add(lblMatricula, 0, 3);
        grid.add(boxMatricula, 1, 3);

        // Identificación
        lblNombreIdentificacion = new Label("DNI:");
        estilizarLabel(lblNombreIdentificacion);
        txtIdentificacion = new TextField();
        txtIdentificacion.setPromptText("Ingrese el DNI/NIF/RFC");
        lblFormatoIdentificacion = new Label();
        lblFormatoIdentificacion.setStyle("-fx-font-size: 11px; -fx-text-fill: #95a5a6;");
        VBox boxIdentificacion = new VBox(5, txtIdentificacion, lblFormatoIdentificacion);
        grid.add(lblNombreIdentificacion, 0, 4);
        grid.add(boxIdentificacion, 1, 4);

        // Tipo de trámite
        Label lblTramite = new Label("Tipo de Trámite:");
        estilizarLabel(lblTramite);
        comboTramite = new ComboBox<>();
        comboTramite.getItems().addAll(TipoTramite.values());
        comboTramite.setValue(TipoTramite.PRIMERA_MATRICULACION);
        comboTramite.setMaxWidth(Double.MAX_VALUE);
        grid.add(lblTramite, 0, 5);
        grid.add(comboTramite, 1, 5);

        // Uso del vehículo
        Label lblUso = new Label("Uso del Vehículo:");
        estilizarLabel(lblUso);
        comboUso = new ComboBox<>();
        comboUso.getItems().addAll(UsoVehiculo.values());
        comboUso.setValue(UsoVehiculo.PARTICULAR);
        comboUso.setMaxWidth(Double.MAX_VALUE);
        grid.add(lblUso, 0, 6);
        grid.add(comboUso, 1, 6);

        // Configurar columnas
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(30);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(70);
        grid.getColumnConstraints().addAll(col1, col2);

        return grid;
    }

    private VBox crearSeccionImplementacion() {
        VBox seccion = new VBox(12);
        seccion.setStyle("-fx-background-color: #f8f9fa; -fx-padding: 15; -fx-background-radius: 8;");

        Label titulo = new Label("3. Seleccione la Implementación (Cómo se Renderiza)");
        titulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Label subtitulo = new Label("El patrón Bridge permite cambiar la implementación sin afectar la abstracción");
        subtitulo.setStyle("-fx-font-size: 12px; -fx-text-fill: #7f8c8d;");

        HBox implBox = new HBox(20);
        implBox.setAlignment(Pos.CENTER);

        grupoImplementacion = new ToggleGroup();

        VBox htmlBox = new VBox(8);
        htmlBox.setAlignment(Pos.CENTER);
        htmlBox.setStyle("-fx-background-color: white; -fx-padding: 15; -fx-background-radius: 8; -fx-cursor: hand;");
        Label iconoHtml = new Label("🌐");
        iconoHtml.setStyle("-fx-font-size: 32px;");
        rbHtml = new RadioButton("HTML Preview");
        rbHtml.setToggleGroup(grupoImplementacion);
        rbHtml.setSelected(true);
        rbHtml.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");
        Label descHtml = new Label("Vista estática con CSS");
        descHtml.setStyle("-fx-font-size: 11px; -fx-text-fill: #95a5a6;");
        htmlBox.getChildren().addAll(iconoHtml, rbHtml, descHtml);
        htmlBox.setOnMouseClicked(e -> rbHtml.setSelected(true));

        VBox javaFxBox = new VBox(8);
        javaFxBox.setAlignment(Pos.CENTER);
        javaFxBox.setStyle("-fx-background-color: white; -fx-padding: 15; -fx-background-radius: 8; -fx-cursor: hand;");
        Label iconoJfx = new Label("💻");
        iconoJfx.setStyle("-fx-font-size: 32px;");
        rbJavaFX = new RadioButton("JavaFX Interactive");
        rbJavaFX.setToggleGroup(grupoImplementacion);
        rbJavaFX.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");
        Label descJfx = new Label("Componentes interactivos");
        descJfx.setStyle("-fx-font-size: 11px; -fx-text-fill: #95a5a6;");
        javaFxBox.getChildren().addAll(iconoJfx, rbJavaFX, descJfx);
        javaFxBox.setOnMouseClicked(e -> rbJavaFX.setSelected(true));

        implBox.getChildren().addAll(htmlBox, javaFxBox);

        seccion.getChildren().addAll(titulo, subtitulo, implBox);
        return seccion;
    }

    private void estilizarLabel(Label label) {
        label.setStyle("-fx-font-weight: bold; -fx-text-fill: #34495e; -fx-font-size: 13px;");
    }

    private void cargarDatos() {
        try {
            // Cargar clientes
            List<Cliente> clientes = clienteController.obtenerTodosLosClientes();
            for (Cliente cliente : clientes) {
                comboCliente.getItems().add(new ClienteWrapper(cliente));
            }

            // Cargar vehículos disponibles
            List<Automovil> vehiculos = vehiculoController.obtenerTodosLosVehiculos();
            for (Automovil vehiculo : vehiculos) {
                if (vehiculo.getEstado().name().equals("DISPONIBLE")) {
                    comboVehiculo.getItems().add(new VehiculoWrapper(vehiculo));
                }
            }

            // Actualizar formatos iniciales
            actualizarFormatosSegunPais();

        } catch (Exception e) {
            mostrarError("Error al cargar datos", e.getMessage());
        }
    }

    private void actualizarFormatosSegunPais() {
        String pais = obtenerPaisSeleccionado();

        switch (pais) {
            case "España":
                lblNombreIdentificacion.setText("DNI:");
                lblFormatoMatricula.setText("Formato: 1234-ABC o M-1234-AA");
                lblFormatoIdentificacion.setText("Formato: 12345678-X");
                break;

            case "Portugal":
                lblNombreIdentificacion.setText("NIF:");
                lblFormatoMatricula.setText("Formato: AA-12-34");
                lblFormatoIdentificacion.setText("Formato: 123456789");
                break;

            case "México":
                lblNombreIdentificacion.setText("RFC:");
                lblFormatoMatricula.setText("Formato: ABC-123-A");
                lblFormatoIdentificacion.setText("Formato: AAAA123456XXX");
                break;
        }
    }

    private String obtenerPaisSeleccionado() {
        if (rbEspana.isSelected()) return "España";
        if (rbPortugal.isSelected()) return "Portugal";
        if (rbMexico.isSelected()) return "México";
        return "España";
    }

    private String obtenerImplementacionSeleccionada() {
        return rbHtml.isSelected() ? "HTML" : "JAVAFX";
    }

    private void generarYMostrarPreview() {
        try {
            // Validar campos
            if (!validarCampos()) {
                return;
            }

            // Crear formulario usando el patrón Bridge
            String pais = obtenerPaisSeleccionado();
            String implementacion = obtenerImplementacionSeleccionada();

            FormularioMatriculacion formulario =
                    formularioController.crearFormulario(pais, implementacion);

            // Llenar datos
            ClienteWrapper clienteWrapper = comboCliente.getValue();
            VehiculoWrapper vehiculoWrapper = comboVehiculo.getValue();

            formulario.setClienteId(clienteWrapper.cliente.getId());
            formulario.setVehiculoId(vehiculoWrapper.vehiculo.getId());
            formulario.setClienteNombre(clienteWrapper.cliente.getNombreCompleto());
            formulario.setVehiculoInfo(vehiculoWrapper.toString());
            formulario.setMatriculaAnterior(txtMatricula.getText().trim());
            formulario.setIdentificacionPropietario(txtIdentificacion.getText().trim());
            formulario.setTipoTramite(comboTramite.getValue());
            formulario.setUsoVehiculo(comboUso.getValue());

            // Validar formulario
            FormularioController.ValidationResult validacion =
                    formularioController.validarFormulario(formulario);

            if (!validacion.isValid()) {
                mostrarError("Validación Fallida", validacion.getErrorMessage());
                return;
            }

            // Guardar en base de datos
            boolean guardado = formularioController.guardarFormulario(formulario);

            if (guardado) {
                // Mostrar preview
                FormularioDAO.FormularioCompleto completo = new FormularioDAO.FormularioCompleto();
                completo.contenidoGenerado = formulario.generaDocumento();

                FormularioDAO.FormularioInfo info = new FormularioDAO.FormularioInfo();
                info.id = formulario.getId();
                info.pais = pais;
                info.tipoImplementacion = implementacion;
                info.clienteNombre = formulario.getClienteNombre();
                info.vehiculoInfo = formulario.getVehiculoInfo();
                info.tipoTramite = formulario.getTipoTramite();
                info.usoVehiculo = formulario.getUsoVehiculo();
                info.matriculaAnterior = formulario.getMatriculaAnterior();
                info.identificacion = formulario.getIdentificacionPropietario();
                info.fechaSolicitud = formulario.getFechaSolicitud();

                completo.info = info;

                VisualizarFormularioDialog preview = new VisualizarFormularioDialog(completo);
                preview.showAndWait();

                setResult(true);
                close();
            } else {
                mostrarError("Error", "No se pudo guardar el formulario");
            }

        } catch (Exception e) {
            mostrarError("Error", "Error al generar formulario: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private boolean validarCampos() {
        if (comboCliente.getValue() == null) {
            mostrarError("Campo requerido", "Debe seleccionar un cliente");
            return false;
        }

        if (comboVehiculo.getValue() == null) {
            mostrarError("Campo requerido", "Debe seleccionar un vehículo");
            return false;
        }

        if (txtMatricula.getText().trim().isEmpty()) {
            mostrarError("Campo requerido", "Debe ingresar la matrícula anterior");
            return false;
        }

        if (txtIdentificacion.getText().trim().isEmpty()) {
            mostrarError("Campo requerido", "Debe ingresar la identificación");
            return false;
        }

        return true;
    }

    private void mostrarError(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    // Clases Wrapper para ComboBox
    private static class ClienteWrapper {
        Cliente cliente;

        ClienteWrapper(Cliente cliente) {
            this.cliente = cliente;
        }

        @Override
        public String toString() {
            return cliente.getNombreCompleto() + " - " + cliente.getTipoCliente();
        }
    }

    private static class VehiculoWrapper {
        Automovil vehiculo;

        VehiculoWrapper(Automovil vehiculo) {
            this.vehiculo = vehiculo;
        }

        @Override
        public String toString() {
            return vehiculo.getMarca() + " " + vehiculo.getModelo() + " " + vehiculo.getAño();
        }
    }
}