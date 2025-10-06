// src/main/java/org/example/patronesautomovil/view/CatalogoPanel.java
package org.example.patronesautomovil.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import org.example.patronesautomovil.controller.VehiculoController;
import org.example.patronesautomovil.model.*;
import javafx.scene.control.CheckBox;
import org.example.patronesautomovil.model.decorator.*;
import javafx.scene.layout.Region;    // ← AGREGAR ESTE
import javafx.scene.layout.HBox;      // ← AGREGAR ESTE


import java.util.List;

public class CatalogoPanel extends VBox {
    private VehiculoController controller;
    private FlowPane gridVehiculos;
    private Label lblEstado;
    private CheckBox chkInfoTecnica;
    private CheckBox chkLogoMarca;
    private CheckBox chkBadgeEstado;

    public CatalogoPanel(VehiculoController controller) {
        this.controller = controller;
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        this.setSpacing(15);
        this.setPadding(new Insets(20));
        this.setStyle("-fx-background-color: #ecf0f1;");

        // NUEVO: Panel de control de decoradores
        HBox panelDecoradores = crearPanelDecoradores();

        // Label de estado
        lblEstado = new Label("Cargando vehículos...");
        lblEstado.setStyle("-fx-font-size: 16px; -fx-text-fill: #7f8c8d; -fx-font-weight: bold;");
        lblEstado.setAlignment(Pos.CENTER);

        // Grid de vehículos
        gridVehiculos = new FlowPane();
        gridVehiculos.setHgap(25);
        gridVehiculos.setVgap(25);
        gridVehiculos.setPadding(new Insets(10));
        gridVehiculos.setStyle("-fx-background-color: transparent;");

        // ScrollPane para el grid
        ScrollPane scrollPane = new ScrollPane(gridVehiculos);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent; " +
                "-fx-background: transparent; " +
                "-fx-border-color: transparent;");
        scrollPane.pannableProperty().set(true);
        scrollPane.hbarPolicyProperty().setValue(ScrollPane.ScrollBarPolicy.NEVER);
        VBox.setVgrow(scrollPane, Priority.ALWAYS);

        this.getChildren().addAll(panelDecoradores, lblEstado, scrollPane);
    }

    private HBox crearPanelDecoradores() {
        HBox panel = new HBox(20);
        panel.setPadding(new Insets(15));
        panel.setAlignment(Pos.CENTER_LEFT);
        panel.setStyle("-fx-background-color: white; " +
                "-fx-background-radius: 10; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 8, 0, 0, 2);");

        Label lblTitulo = new Label("Decoradores de Vista:");
        lblTitulo.setStyle("-fx-font-size: 14px; " +
                "-fx-font-weight: bold; " +
                "-fx-text-fill: #9b59b6;");

        chkInfoTecnica = new CheckBox("Información Técnica");
        chkInfoTecnica.setStyle("-fx-font-size: 12px;");
        chkInfoTecnica.setSelected(false);
        chkInfoTecnica.setOnAction(e -> cargarVehiculos());

        chkLogoMarca = new CheckBox("Logo de Marca");
        chkLogoMarca.setStyle("-fx-font-size: 12px;");
        chkLogoMarca.setSelected(false);
        chkLogoMarca.setOnAction(e -> cargarVehiculos());

        chkBadgeEstado = new CheckBox("Badges de Estado");
        chkBadgeEstado.setStyle("-fx-font-size: 12px;");
        chkBadgeEstado.setSelected(false);
        chkBadgeEstado.setOnAction(e -> cargarVehiculos());

        Label lblInfo = new Label("Patrón DECORATOR");
        lblInfo.setStyle("-fx-font-size: 10px; " +
                "-fx-text-fill: #95a5a6; " +
                "-fx-font-style: italic;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        panel.getChildren().addAll(
                lblTitulo,
                chkInfoTecnica,
                chkLogoMarca,
                chkBadgeEstado,
                spacer,
                lblInfo
        );

        return panel;
    }

    public void cargarVehiculos() {
        try {
            // Obtener todos los vehículos (Autos + Scooters)
            List<Object> vehiculos = controller.obtenerTodosLosVehiculosMixtos();
            mostrarVehiculos(vehiculos);

            // Contar cuántos autos y scooters hay
            long numAutos = vehiculos.stream()
                    .filter(v -> v instanceof Automovil)
                    .count();
            long numScooters = vehiculos.stream()
                    .filter(v -> v instanceof Scooter)
                    .count();

            actualizarEstado(String.format("Total: %d vehículos (%d autos, %d scooters)",
                    vehiculos.size(), numAutos, numScooters));
        } catch (Exception e) {
            actualizarEstado("Error al cargar vehículos: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void filtrarPorEnergia(TipoEnergia tipoEnergia) {
        try {
            // Obtener todos los vehículos y filtrar por tipo de energía
            List<Object> todosLosVehiculos = controller.obtenerTodosLosVehiculosMixtos();

            List<Object> vehiculosFiltrados = todosLosVehiculos.stream()
                    .filter(v -> {
                        if (v instanceof Automovil auto) {
                            return auto.getTipoEnergia() == tipoEnergia;
                        } else if (v instanceof Scooter scooter) {
                            return scooter.getTipoEnergia() == tipoEnergia;
                        }
                        return false;
                    })
                    .toList();

            mostrarVehiculos(vehiculosFiltrados);
            actualizarEstado(vehiculosFiltrados.size() + " vehículos de tipo " + tipoEnergia.getDescripcion());
        } catch (Exception e) {
            actualizarEstado("Error al filtrar: " + e.getMessage());
        }
    }

    public void filtrarPorPrecio(double min, double max) {
        try {
            // Obtener todos los vehículos y filtrar por rango de precio
            List<Object> todosLosVehiculos = controller.obtenerTodosLosVehiculosMixtos();

            List<Object> vehiculosFiltrados = todosLosVehiculos.stream()
                    .filter(v -> {
                        double precio = 0;
                        if (v instanceof Automovil auto) {
                            precio = auto.getPrecio();
                        } else if (v instanceof Scooter scooter) {
                            precio = scooter.getPrecio();
                        }
                        return precio >= min && precio <= max;
                    })
                    .toList();

            mostrarVehiculos(vehiculosFiltrados);
            actualizarEstado(String.format("%d vehículos entre $%,.0f y $%,.0f",
                    vehiculosFiltrados.size(), min, max));
        } catch (Exception e) {
            actualizarEstado("Error al filtrar: " + e.getMessage());
        }
    }

    public void buscarPorTexto(String texto) {
        try {
            // Obtener todos los vehículos y buscar por texto
            List<Object> todosLosVehiculos = controller.obtenerTodosLosVehiculosMixtos();

            String textoBusqueda = texto.toLowerCase();

            List<Object> vehiculosEncontrados = todosLosVehiculos.stream()
                    .filter(v -> {
                        String marca = "";
                        String modelo = "";

                        if (v instanceof Automovil auto) {
                            marca = auto.getMarca().toLowerCase();
                            modelo = auto.getModelo().toLowerCase();
                        } else if (v instanceof Scooter scooter) {
                            marca = scooter.getMarca().toLowerCase();
                            modelo = scooter.getModelo().toLowerCase();
                        }

                        return marca.contains(textoBusqueda) || modelo.contains(textoBusqueda);
                    })
                    .toList();

            mostrarVehiculos(vehiculosEncontrados);
            actualizarEstado(vehiculosEncontrados.size() + " resultados para: \"" + texto + "\"");
        } catch (Exception e) {
            actualizarEstado("Error en búsqueda: " + e.getMessage());
        }
    }

    private void mostrarVehiculos(List<Object> vehiculos) {
        gridVehiculos.getChildren().clear();

        if (vehiculos.isEmpty()) {
            VBox emptyBox = new VBox(20);
            emptyBox.setAlignment(Pos.CENTER);
            emptyBox.setPadding(new Insets(100));

            Label lblVacio = new Label("📭");
            lblVacio.setStyle("-fx-font-size: 80px;");

            Label lblMensaje = new Label("No se encontraron vehículos");
            lblMensaje.setStyle("-fx-font-size: 20px; -fx-text-fill: #95a5a6; -fx-font-weight: bold;");

            emptyBox.getChildren().addAll(lblVacio, lblMensaje);
            gridVehiculos.getChildren().add(emptyBox);
        } else {
            for (Object vehiculo : vehiculos) {
                if (vehiculo instanceof Automovil automovil) {
                    // APLICAR PATRÓN DECORATOR
                    VBox card = crearVehiculoConDecoradores(automovil);
                    gridVehiculos.getChildren().add(card);
                } else if (vehiculo instanceof Scooter scooter) {
                    ScooterCard card = new ScooterCard(scooter, controller);
                    card.setOnActualizar(() -> cargarVehiculos());
                    gridVehiculos.getChildren().add(card);
                }
            }
        }
    }

    private VBox crearVehiculoConDecoradores(Automovil automovil) {
        // Componente base
        ComponenteGraficoVehiculo componente = new VistaVehiculoBase(automovil);

        // Aplicar decoradores según selección del usuario
        if (chkInfoTecnica.isSelected()) {
            componente = new InformacionTecnicaDecorador(componente);
        }

        if (chkLogoMarca.isSelected()) {
            componente = new LogoMarcaDecorador(componente);
        }

        if (chkBadgeEstado.isSelected()) {
            componente = new BadgeEstadoDecorador(componente);
        }

        // Visualizar componente decorado
        VBox cardDecorada = componente.visualizar();

        // Agregar eventos de hover
        cardDecorada.setOnMouseEntered(e ->
                cardDecorada.setStyle(cardDecorada.getStyle() +
                        "-fx-scale-x: 1.02; -fx-scale-y: 1.02;")
        );
        cardDecorada.setOnMouseExited(e ->
                cardDecorada.setStyle(cardDecorada.getStyle()
                        .replace("-fx-scale-x: 1.02; -fx-scale-y: 1.02;", ""))
        );

        return cardDecorada;
    }

    private void actualizarEstado(String mensaje) {
        lblEstado.setText(mensaje);
    }
}