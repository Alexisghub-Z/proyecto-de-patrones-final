// src/main/java/org/example/patronesautomovil/view/composite/GestionFlotasPanel.java
package org.example.patronesautomovil.view.composite;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import org.example.patronesautomovil.controller.ClienteController;
import org.example.patronesautomovil.controller.FlotaController;
import org.example.patronesautomovil.controller.VehiculoController;
import org.example.patronesautomovil.model.composite.*;
import org.example.patronesautomovil.model.factorymethod.Cliente;
import org.example.patronesautomovil.model.factorymethod.ClienteEmpresa;

import java.util.List;

public class GestionFlotasPanel extends BorderPane {
    private FlotaController flotaController;
    private ClienteController clienteController;
    private VehiculoController vehiculoController;

    private ComboBox<ClienteEmpresa> cmbEmpresas;
    private TreeView<ComponenteFlota> treeFlotas;
    private Label lblEstadisticas;
    private VBox panelDetalles;

    public GestionFlotasPanel(FlotaController flotaController,
                              ClienteController clienteController,
                              VehiculoController vehiculoController) {
        this.flotaController = flotaController;
        this.clienteController = clienteController;
        this.vehiculoController = vehiculoController;

        inicializarComponentes();
        cargarEmpresas();
    }

    private void inicializarComponentes() {
        this.setPadding(new Insets(20));
        this.setStyle("-fx-background-color: #ecf0f1;");

        // Panel superior: Selector de empresa
        VBox topPanel = crearPanelSuperior();
        this.setTop(topPanel);

        // Panel central: TreeView con la jerarquía
        VBox centerPanel = crearPanelCentral();
        this.setCenter(centerPanel);

        // Panel derecho: Detalles y estadísticas
        panelDetalles = crearPanelDetalles();
        this.setRight(panelDetalles);
    }

    private VBox crearPanelSuperior() {
        VBox panel = new VBox(15);
        panel.setPadding(new Insets(0, 0, 20, 0));

        // Título
        Label titulo = new Label("📊 Gestión de Flotas de Vehículos");
        titulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        // Selector de empresa
        HBox selectorBox = new HBox(15);
        selectorBox.setAlignment(Pos.CENTER_LEFT);

        Label lblEmpresa = new Label("Empresa:");
        lblEmpresa.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        cmbEmpresas = new ComboBox<>();
        cmbEmpresas.setPromptText("Seleccione una empresa...");
        cmbEmpresas.setPrefWidth(300);
        cmbEmpresas.setStyle("-fx-font-size: 13px;");
        cmbEmpresas.setOnAction(e -> cargarFlotasEmpresa());

        Button btnRefrescar = new Button("🔄 Refrescar");
        estilizarBoton(btnRefrescar, "#3498db");
        btnRefrescar.setOnAction(e -> {
            cargarEmpresas();
            cargarFlotasEmpresa();
        });

        selectorBox.getChildren().addAll(lblEmpresa, cmbEmpresas, btnRefrescar);

        panel.getChildren().addAll(titulo, selectorBox);
        return panel;
    }

    private VBox crearPanelCentral() {
        VBox panel = new VBox(15);
        VBox.setVgrow(panel, Priority.ALWAYS);

        // Barra de herramientas
        HBox toolbar = crearBarraHerramientas();

        // TreeView
        treeFlotas = new TreeView<>();
        treeFlotas.setShowRoot(false);
        treeFlotas.setPrefHeight(500);
        treeFlotas.setStyle("-fx-font-size: 13px;");
        VBox.setVgrow(treeFlotas, Priority.ALWAYS);

        // Cell factory personalizada para mostrar íconos
        treeFlotas.setCellFactory(tv -> new TreeCell<>() {
            @Override
            protected void updateItem(ComponenteFlota item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText(item.toStringDetalle());
                    setStyle("-fx-padding: 5;");
                }
            }
        });

        // Listener para selección
        treeFlotas.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> {
                    if (newVal != null) {
                        mostrarDetallesComponente(newVal.getValue());
                    }
                }
        );

        // Label de estado vacío
        Label lblVacio = new Label("📭\n\nSeleccione una empresa para ver sus flotas");
        lblVacio.setStyle("-fx-font-size: 16px; -fx-text-fill: #95a5a6; " +
                "-fx-alignment: center;");
        lblVacio.setAlignment(Pos.CENTER);
        lblVacio.setMaxWidth(Double.MAX_VALUE);
        lblVacio.setMaxHeight(Double.MAX_VALUE);
        VBox.setVgrow(lblVacio, Priority.ALWAYS);

        StackPane stackPane = new StackPane();
        stackPane.getChildren().addAll(lblVacio, treeFlotas);
        VBox.setVgrow(stackPane, Priority.ALWAYS);

        // Mostrar label vacío inicialmente
        treeFlotas.setVisible(false);

        panel.getChildren().addAll(toolbar, stackPane);
        return panel;
    }

    private HBox crearBarraHerramientas() {
        HBox toolbar = new HBox(10);
        toolbar.setAlignment(Pos.CENTER_LEFT);
        toolbar.setPadding(new Insets(10));
        toolbar.setStyle("-fx-background-color: white; -fx-background-radius: 10; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);");

        Button btnNuevoGrupo = new Button("📁 Nuevo Grupo");
        estilizarBoton(btnNuevoGrupo, "#27ae60");
        btnNuevoGrupo.setOnAction(e -> crearNuevoGrupo());

        Button btnAgregarVehiculo = new Button("🚗 Agregar Vehículo");
        estilizarBoton(btnAgregarVehiculo, "#3498db");
        btnAgregarVehiculo.setOnAction(e -> agregarVehiculo());

        Button btnEliminar = new Button("🗑️ Eliminar");
        estilizarBoton(btnEliminar, "#e74c3c");
        btnEliminar.setOnAction(e -> eliminarSeleccionado());

        Button btnRenombrar = new Button("✏️ Renombrar");
        estilizarBoton(btnRenombrar, "#f39c12");
        btnRenombrar.setOnAction(e -> renombrarSeleccionado());

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button btnExpandir = new Button("📖 Expandir Todo");
        estilizarBotonSecundario(btnExpandir);
        btnExpandir.setOnAction(e -> expandirTodo(treeFlotas.getRoot(), true));

        Button btnContraer = new Button("📕 Contraer Todo");
        estilizarBotonSecundario(btnContraer);
        btnContraer.setOnAction(e -> expandirTodo(treeFlotas.getRoot(), false));

        toolbar.getChildren().addAll(
                btnNuevoGrupo, btnAgregarVehiculo, btnEliminar, btnRenombrar,
                spacer, btnExpandir, btnContraer
        );

        return toolbar;
    }

    private VBox crearPanelDetalles() {
        VBox panel = new VBox(15);
        panel.setPadding(new Insets(0, 0, 0, 20));
        panel.setPrefWidth(350);
        panel.setStyle("-fx-background-color: white; -fx-background-radius: 15; " +
                "-fx-padding: 20; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);");

        Label titulo = new Label("📈 Estadísticas");
        titulo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        lblEstadisticas = new Label("Seleccione una empresa");
        lblEstadisticas.setStyle("-fx-font-size: 13px; -fx-text-fill: #7f8c8d;");
        lblEstadisticas.setWrapText(true);

        Separator separator = new Separator();

        Label lblInfo = new Label("ℹ️ Información del Patrón COMPOSITE");
        lblInfo.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: #9b59b6;");

        Label lblDescripcion = new Label(
                "Este patrón permite organizar vehículos en una estructura " +
                        "jerárquica de árbol.\n\n" +
                        "• Los GRUPOS pueden contener vehículos y otros grupos\n" +
                        "• Los VEHÍCULOS son elementos finales (hojas)\n" +
                        "• Los cálculos son RECURSIVOS automáticamente"
        );
        lblDescripcion.setStyle("-fx-font-size: 11px; -fx-text-fill: #7f8c8d; " +
                "-fx-background-color: #f8f9fa; -fx-padding: 10; " +
                "-fx-background-radius: 8;");
        lblDescripcion.setWrapText(true);

        panel.getChildren().addAll(titulo, lblEstadisticas, separator, lblInfo, lblDescripcion);
        return panel;
    }

    private void cargarEmpresas() {
        try {
            List<Cliente> clientes = clienteController.obtenerTodosLosClientes();

            // Guardar la empresa actualmente seleccionada
            ClienteEmpresa empresaActual = cmbEmpresas.getValue();

            // Remover temporalmente el listener para evitar bucles
            cmbEmpresas.setOnAction(null);

            cmbEmpresas.getItems().clear();

            for (Cliente cliente : clientes) {
                if (cliente instanceof ClienteEmpresa empresa) {
                    cmbEmpresas.getItems().add(empresa);
                }
            }

            // Restaurar el listener
            cmbEmpresas.setOnAction(e -> cargarFlotasEmpresa());

            // Restaurar la selección anterior o seleccionar la primera
            if (empresaActual != null && cmbEmpresas.getItems().contains(empresaActual)) {
                cmbEmpresas.setValue(empresaActual);
            } else if (!cmbEmpresas.getItems().isEmpty()) {
                cmbEmpresas.getSelectionModel().selectFirst();
            }

            cargarFlotasEmpresa();

        } catch (Exception e) {
            mostrarError("Error al cargar empresas", e.getMessage());
            e.printStackTrace();
        }
    }

    private void cargarFlotasEmpresa() {
        ClienteEmpresa empresa = cmbEmpresas.getValue();

        if (empresa == null) {
            treeFlotas.setRoot(null);
            treeFlotas.setVisible(false);
            lblEstadisticas.setText("Seleccione una empresa");
            return;
        }

        try {
            List<ComponenteFlota> flotasRaiz = flotaController.obtenerFlotasCliente(empresa.getId());

            TreeItem<ComponenteFlota> root = new TreeItem<>();
            root.setExpanded(true); // Expandir la raíz por defecto

            if (flotasRaiz.isEmpty()) {
                // Si no hay flotas, mostrar mensaje pero mantener visible el TreeView
                treeFlotas.setRoot(root);
                treeFlotas.setVisible(true);
                lblEstadisticas.setText("No hay flotas creadas.\nUse 'Nuevo Grupo' para comenzar.");
            } else {
                for (ComponenteFlota flota : flotasRaiz) {
                    TreeItem<ComponenteFlota> item = construirArbolRecursivo(flota);
                    root.getChildren().add(item);
                }

                treeFlotas.setRoot(root);
                treeFlotas.setVisible(true);
                expandirTodo(root, true);

                actualizarEstadisticas(empresa.getId());
            }

        } catch (Exception e) {
            mostrarError("Error al cargar flotas", e.getMessage());
            e.printStackTrace(); // Para debug
            treeFlotas.setVisible(false);
        }
    }

    private TreeItem<ComponenteFlota> construirArbolRecursivo(ComponenteFlota componente) {
        TreeItem<ComponenteFlota> item = new TreeItem<>(componente);

        if (componente instanceof GrupoFlota grupo) {
            for (ComponenteFlota hijo : grupo.getComponentes()) {
                TreeItem<ComponenteFlota> hijoItem = construirArbolRecursivo(hijo);
                item.getChildren().add(hijoItem);
            }
        }

        return item;
    }

    private void actualizarEstadisticas(String clienteId) {
        try {
            List<ComponenteFlota> flotas = flotaController.obtenerFlotasCliente(clienteId);

            int totalVehiculos = 0;
            double valorTotal = 0.0;
            double costoMantenimiento = 0.0;

            for (ComponenteFlota flota : flotas) {
                totalVehiculos += flota.contarVehiculos();
                valorTotal += flota.calcularValorTotal();
                costoMantenimiento += flota.calculaCosteMantenimiento();
            }

            String stats = String.format(
                    "🚗 Total de Vehículos: %d\n\n" +
                            "💰 Valor Total: $%,.2f\n\n" +
                            "🔧 Costo Mantenimiento: $%.2f\n" +
                            "   ($%.2f por vehículo)\n\n" +
                            "📊 Grupos: %d",
                    totalVehiculos,
                    valorTotal,
                    costoMantenimiento,
                    ComponenteFlota.COSTE_UNITARIO_VEHICULO,
                    contarGrupos(flotas)
            );

            lblEstadisticas.setText(stats);

        } catch (Exception e) {
            lblEstadisticas.setText("Error al calcular estadísticas");
        }
    }

    private int contarGrupos(List<ComponenteFlota> componentes) {
        int total = 0;
        for (ComponenteFlota c : componentes) {
            if (c instanceof GrupoFlota grupo) {
                total++;
                total += contarGrupos(grupo.getComponentes());
            }
        }
        return total;
    }

    private void mostrarDetallesComponente(ComponenteFlota componente) {
        String detalles;

        if (componente instanceof VehiculoFlota vehiculo) {
            detalles = String.format(
                    "🚗 VEHÍCULO\n\n" +
                            "Nombre: %s\n" +
                            "Marca: %s\n" +
                            "Modelo: %s\n" +
                            "Año: %d\n" +
                            "Valor: $%,.2f\n" +
                            "Mantenimiento: $%.2f",
                    vehiculo.getNombre(),
                    vehiculo.getMarca(),
                    vehiculo.getModelo(),
                    vehiculo.getAño(),
                    vehiculo.getPrecio(),
                    vehiculo.calculaCosteMantenimiento()
            );
        } else if (componente instanceof GrupoFlota grupo) {
            detalles = String.format(
                    "📁 GRUPO\n\n" +
                            "Nombre: %s\n" +
                            "Vehículos: %d\n" +
                            "Componentes: %d\n" +
                            "Valor Total: $%,.2f\n" +
                            "Costo Mant.: $%.2f",
                    grupo.getNombre(),
                    grupo.contarVehiculos(),
                    grupo.getTotalComponentes(),
                    grupo.calcularValorTotal(),
                    grupo.calculaCosteMantenimiento()
            );
        } else {
            detalles = "Seleccione un elemento";
        }

        lblEstadisticas.setText(detalles);
    }

    private void crearNuevoGrupo() {
        ClienteEmpresa empresa = cmbEmpresas.getValue();
        if (empresa == null) {
            mostrarAdvertencia("Seleccione una empresa primero");
            return;
        }

        TreeItem<ComponenteFlota> seleccionado = treeFlotas.getSelectionModel().getSelectedItem();

        CrearGrupoFlotaDialog dialogo = new CrearGrupoFlotaDialog(empresa, seleccionado);
        dialogo.showAndWait().ifPresent(resultado -> {
            try {
                String padreId = resultado.get("padreId");
                String nombre = resultado.get("nombre");

                // Validar que el nombre no sea null
                if (nombre == null || nombre.trim().isEmpty()) {
                    mostrarError("Error", "El nombre no puede estar vacío");
                    return;
                }

                GrupoFlota grupo = flotaController.crearGrupoFlota(nombre, empresa.getId(), padreId);

                if (grupo != null) {
                    cargarFlotasEmpresa(); // Recargar ANTES del mensaje
                    mostrarExito("Grupo creado correctamente");
                } else {
                    mostrarError("Error", "No se pudo crear el grupo");
                }

            } catch (Exception e) {
                mostrarError("Error al crear grupo", e.getMessage());
                e.printStackTrace(); // Para debug
            }
        });
    }

    private void agregarVehiculo() {
        ClienteEmpresa empresa = cmbEmpresas.getValue();
        if (empresa == null) {
            mostrarAdvertencia("Seleccione una empresa primero");
            return;
        }

        TreeItem<ComponenteFlota> seleccionado = treeFlotas.getSelectionModel().getSelectedItem();

        AgregarVehiculoAFlotaDialog dialogo = new AgregarVehiculoAFlotaDialog(
                empresa, vehiculoController, seleccionado
        );

        dialogo.showAndWait().ifPresent(resultado -> {
            try {
                VehiculoFlota vehiculo = flotaController.agregarVehiculoAFlota(
                        resultado.get("nombre"),
                        empresa.getId(),
                        resultado.get("vehiculoId"),
                        resultado.get("marca"),
                        resultado.get("modelo"),
                        Integer.parseInt(resultado.get("año")),
                        Double.parseDouble(resultado.get("precio")),
                        resultado.get("padreId")
                );

                if (vehiculo != null) {
                    cargarFlotasEmpresa(); // Recargar ANTES del mensaje
                    mostrarExito("Vehículo agregado a la flota");
                } else {
                    mostrarError("Error", "No se pudo agregar el vehículo");
                }

            } catch (NumberFormatException e) {
                mostrarError("Error", "Datos numéricos inválidos");
            } catch (Exception e) {
                mostrarError("Error al agregar vehículo", e.getMessage());
                e.printStackTrace(); // Para debug
            }
        });
    }

    private void eliminarSeleccionado() {
        TreeItem<ComponenteFlota> seleccionado = treeFlotas.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarAdvertencia("Seleccione un elemento para eliminar");
            return;
        }

        ComponenteFlota componente = seleccionado.getValue();

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar Eliminación");
        confirmacion.setHeaderText("¿Está seguro de eliminar este elemento?");
        confirmacion.setContentText(
                componente.toStringDetalle() + "\n\n" +
                        (componente instanceof GrupoFlota ?
                                "⚠️ Se eliminarán también todos sus componentes" : "")
        );

        confirmacion.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    flotaController.eliminarComponente(componente.getId());
                    cargarFlotasEmpresa();
                    mostrarExito("Elemento eliminado correctamente");
                } catch (Exception e) {
                    mostrarError("Error al eliminar", e.getMessage());
                }
            }
        });
    }

    private void renombrarSeleccionado() {
        TreeItem<ComponenteFlota> seleccionado = treeFlotas.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarAdvertencia("Seleccione un elemento para renombrar");
            return;
        }

        ComponenteFlota componente = seleccionado.getValue();

        TextInputDialog dialogo = new TextInputDialog(componente.getNombre());
        dialogo.setTitle("Renombrar");
        dialogo.setHeaderText("Renombrar elemento");
        dialogo.setContentText("Nuevo nombre:");

        dialogo.showAndWait().ifPresent(nuevoNombre -> {
            if (!nuevoNombre.trim().isEmpty()) {
                try {
                    flotaController.renombrarComponente(componente.getId(), nuevoNombre.trim());
                    cargarFlotasEmpresa();
                    mostrarExito("Elemento renombrado correctamente");
                } catch (Exception e) {
                    mostrarError("Error al renombrar", e.getMessage());
                }
            }
        });
    }

    private void expandirTodo(TreeItem<?> item, boolean expandir) {
        if (item == null) return;

        item.setExpanded(expandir);
        for (TreeItem<?> child : item.getChildren()) {
            expandirTodo(child, expandir);
        }
    }

    private void estilizarBoton(Button boton, String color) {
        boton.setStyle(String.format(
                "-fx-background-color: %s; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 13px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-padding: 8 15; " +
                        "-fx-background-radius: 8; " +
                        "-fx-cursor: hand;", color
        ));
        boton.setOnMouseEntered(e -> boton.setOpacity(0.8));
        boton.setOnMouseExited(e -> boton.setOpacity(1.0));
    }

    private void estilizarBotonSecundario(Button boton) {
        boton.setStyle(
                "-fx-background-color: transparent; " +
                        "-fx-text-fill: #7f8c8d; " +
                        "-fx-font-size: 12px; " +
                        "-fx-padding: 8 15; " +
                        "-fx-border-color: #bdc3c7; " +
                        "-fx-border-width: 1; " +
                        "-fx-border-radius: 8; " +
                        "-fx-background-radius: 8; " +
                        "-fx-cursor: hand;"
        );
        boton.setOnMouseEntered(e -> boton.setStyle(boton.getStyle() + "-fx-background-color: #ecf0f1;"));
        boton.setOnMouseExited(e -> boton.setStyle(boton.getStyle().replace("-fx-background-color: #ecf0f1;", "")));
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

    private void mostrarAdvertencia(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Advertencia");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}