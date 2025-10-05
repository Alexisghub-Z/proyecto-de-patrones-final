// src/main/java/org/example/patronesautomovil/view/VehiculoCard.java
package org.example.patronesautomovil.view;


import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import org.example.patronesautomovil.controller.VehiculoController;
import org.example.patronesautomovil.model.*;

public class VehiculoCard extends VBox {
    private Automovil automovil;
    private VehiculoController controller;
    private Runnable onActualizar;

    public VehiculoCard(Automovil automovil, VehiculoController controller) {
        this.automovil = automovil;
        this.controller = controller;
        inicializarCard();
    }

    private void inicializarCard() {
        this.setPrefSize(350, 450);
        this.setMaxSize(350, 450);
        this.setStyle("-fx-background-color: white; " +
                "-fx-background-radius: 15; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 15, 0, 0, 5); " +
                "-fx-cursor: hand;");
        this.setPadding(new Insets(0));

        // Efecto hover
        this.setOnMouseEntered(e ->
                this.setStyle(this.getStyle() + "-fx-scale-x: 1.02; -fx-scale-y: 1.02;")
        );
        this.setOnMouseExited(e ->
                this.setStyle(this.getStyle().replace("-fx-scale-x: 1.02; -fx-scale-y: 1.02;", ""))
        );

        // Header con icono de energía y estado
        HBox header = crearHeader();

        // Imagen del vehículo (simulada con color)
        Pane imagenVehiculo = crearImagenVehiculo();

        // Información del vehículo
        VBox infoBox = crearInfoBox();

        // Botones de acción
        HBox botonesBox = crearBotones();

        this.getChildren().addAll(header, imagenVehiculo, infoBox, botonesBox);
    }

    private HBox crearHeader() {
        HBox header = new HBox();
        header.setPadding(new Insets(15));
        header.setAlignment(Pos.CENTER);
        header.setStyle(String.format("-fx-background-color: %s; " +
                        "-fx-background-radius: 15 15 0 0;",
                obtenerColorPorTipoEnergia()));

        Label lblTipoEnergia = new Label(automovil.getTipoEnergia().toString());
        lblTipoEnergia.setStyle("-fx-text-fill: white; " +
                "-fx-font-size: 16px; " +
                "-fx-font-weight: bold;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label lblEstado = new Label(automovil.getEstado().getDescripcion());
        lblEstado.setStyle("-fx-text-fill: white; " +
                "-fx-font-size: 12px; " +
                "-fx-background-color: rgba(255,255,255,0.3); " +
                "-fx-padding: 5 10; " +
                "-fx-background-radius: 15;");

        header.getChildren().addAll(lblTipoEnergia, spacer, lblEstado);
        return header;
    }

    private Pane crearImagenVehiculo() {
        StackPane imagenPane = new StackPane();
        imagenPane.setPrefHeight(180);
        imagenPane.setStyle(String.format(
                "-fx-background-color: linear-gradient(to bottom right, %s, %s);",
                obtenerColorPorTipoEnergia(),
                ajustarBrillo(obtenerColorPorTipoEnergia(), -0.2)
        ));

        try {
            // Intentar cargar imagen desde URL
            String imagenUrl = obtenerImagenUrl();

            if (imagenUrl != null && !imagenUrl.isEmpty()) {
                Image imagen = new Image(imagenUrl, true); // true = carga en background
                ImageView imageView = new ImageView(imagen);
                imageView.setFitWidth(340);
                imageView.setFitHeight(180);
                imageView.setPreserveRatio(true);
                imageView.setSmooth(true);

                // Listener para verificar si la imagen cargó correctamente
                imagen.errorProperty().addListener((obs, oldVal, newVal) -> {
                    if (newVal) {
                        // Si hay error, mostrar icono por defecto
                        mostrarIconoPorDefecto(imagenPane);
                    }
                });

                // Si la imagen se carga correctamente, la mostramos
                imagen.progressProperty().addListener((obs, oldVal, newVal) -> {
                    if (newVal.doubleValue() >= 1.0) {
                        imagenPane.getChildren().clear();
                        imagenPane.getChildren().add(imageView);
                    }
                });

                // Mientras carga, mostrar icono
                mostrarIconoPorDefecto(imagenPane);

            } else {
                // No hay URL, mostrar icono por defecto
                mostrarIconoPorDefecto(imagenPane);
            }
        } catch (Exception e) {
            // Error al cargar, mostrar icono por defecto
            mostrarIconoPorDefecto(imagenPane);
        }

        return imagenPane;
    }


    private void mostrarIconoPorDefecto(StackPane imagenPane) {
        Label iconoVehiculo = new Label(obtenerIconoVehiculo());
        iconoVehiculo.setStyle("-fx-font-size: 80px; -fx-opacity: 0.3;");
        imagenPane.getChildren().clear();
        imagenPane.getChildren().add(iconoVehiculo);
    }

    private String obtenerIconoVehiculo() {
        return switch (automovil.getTipoEnergia()) {
            case ELECTRICIDAD -> "⚡🚗";
            case GASOLINA -> "⛽🚗";
            case DIESEL -> "🛢️🚗";
            case HIBRIDO -> "🔋🚗";
        };
    }

    // Método para obtener la URL de la imagen desde la base de datos
    private String obtenerImagenUrl() {
        // Primero intenta obtener la URL guardada en la base de datos
        String urlBD = automovil.getImagenUrl();

        if (urlBD != null && !urlBD.trim().isEmpty()) {
            return urlBD.trim();
        }

        // Si no hay URL en la BD, usar imagen por defecto según marca
        return obtenerImagenPorDefecto();
    }


    // Método para obtener la URL de la imagen
// Este método necesita que agregues el campo imagenUrl al modelo Automovil
    private String obtenerImagenPorDefecto() {
        // URLs por defecto según la marca (solo si no hay imagen en BD)
        return switch (automovil.getMarca().toLowerCase()) {
            case "tesla" -> "https://digitalassets.tesla.com/tesla-contents/image/upload/f_auto,q_auto/Model-3-Main-Hero-Desktop-LHD.png";
            case "ford" -> "https://www.ford.mx/content/dam/Ford/website-assets/latam/mx/nameplate/lobo/2025/showroom/ford-lobo-2025-camioneta-pickup-carga-trabajo-lujo-caracteristicas.jpg.dam.480.high.jpg/1738764820641.jpg";
            case "toyota" -> "https://www.toyota.mx/adobe/dynamicmedia/deliver/dm-aid--354862a3-d241-4a96-80d9-d2b4ef21ddf2/rav4limited-c-02-carousel-features-exterior.jpg?preferwebp=true&quality=85";
            case "audi" -> "https://mediaservice.audi.com/media/fast/H4sIAAAAAAAAAFvzloG1tIiBOTrayfuvpGh6-m1zJgaGigIGBgZGoDhTtNOaz-I_2DhCHsCEtzEwF-SlMwJZKUycmbmJ6an6QD4_I3taTmV-aUkxO0grTxNXu7uebK4Wa8-m020r5pvtvP7wIwMrUBfjIiDBzAYk-MKBBKcnA5gEmXcARASA-Ey2zAwMrBVARiQDCPDxlRblFCQWJebqlWemlGQIahgQCYTZXVxDHD19ggFVylB_6QAAAA";
            case "bmw" -> "https://www.bmw.com/content/dam/bmw/marketBMWCOM/bmw_com/categories/performance/3-series/sedan/images/BMW-3-Series-Sedan-inspire-gallery-exterior-1920x1080-02.jpg";
            case "chevrolet" -> "https://www.chevrolet.com/content/dam/chevrolet/na/us/english/index/vehicles/2024/performance/camaro/mov/01-images/2024-camaro-masthead-01.jpg";
            default -> null; // Sin imagen, mostrará icono
        };
    }
    private VBox crearInfoBox() {
        VBox infoBox = new VBox(10);
        infoBox.setPadding(new Insets(20, 15, 15, 15));

        // Marca y modelo
        Label lblMarcaModelo = new Label(automovil.getMarca() + " " + automovil.getModelo());
        lblMarcaModelo.setStyle("-fx-font-size: 20px; " +
                "-fx-font-weight: bold; " +
                "-fx-text-fill: #2c3e50;");
        lblMarcaModelo.setWrapText(true);

        // Año
        Label lblAño = new Label("Año: " + automovil.getAño());
        lblAño.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d;");

        // Detalles técnicos
        HBox detallesBox = new HBox(15);
        detallesBox.setAlignment(Pos.CENTER_LEFT);

        Label lblPotencia = new Label("⚡ " + automovil.getPotencia() + " CV");
        lblPotencia.setStyle("-fx-font-size: 13px; " +
                "-fx-text-fill: #34495e; " +
                "-fx-background-color: #ecf0f1; " +
                "-fx-padding: 5 10; " +
                "-fx-background-radius: 5;");

        Label lblColor = new Label("🎨 " + automovil.getColor());
        lblColor.setStyle("-fx-font-size: 13px; " +
                "-fx-text-fill: #34495e; " +
                "-fx-background-color: #ecf0f1; " +
                "-fx-padding: 5 10; " +
                "-fx-background-radius: 5;");

        detallesBox.getChildren().addAll(lblPotencia, lblColor);

        // Información específica según tipo
        Label lblInfoEspecifica = new Label(obtenerInfoEspecifica());
        lblInfoEspecifica.setStyle("-fx-font-size: 12px; -fx-text-fill: #95a5a6;");
        lblInfoEspecifica.setWrapText(true);

        // Precio
        Label lblPrecio = new Label(String.format("$%,.2f", automovil.getPrecio()));
        lblPrecio.setStyle("-fx-font-size: 24px; " +
                "-fx-font-weight: bold; " +
                "-fx-text-fill: #27ae60;");

        infoBox.getChildren().addAll(lblMarcaModelo, lblAño, detallesBox, lblInfoEspecifica, lblPrecio);
        return infoBox;
    }

    private HBox crearBotones() {
        HBox botonesBox = new HBox(10);
        botonesBox.setPadding(new Insets(0, 15, 15, 15));
        botonesBox.setAlignment(Pos.CENTER);

        Button btnVer = new Button("👁️ Ver Detalles");
        btnVer.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(btnVer, Priority.ALWAYS);
        estilizarBoton(btnVer, "#3498db");
        btnVer.setOnAction(e -> verDetalles());

        Button btnEliminar = new Button("🗑️");
        estilizarBoton(btnEliminar, "#e74c3c");
        btnEliminar.setOnAction(e -> eliminarVehiculo());

        botonesBox.getChildren().addAll(btnVer, btnEliminar);
        return botonesBox;
    }

    private String obtenerColorPorTipoEnergia() {
        return switch (automovil.getTipoEnergia()) {
            case ELECTRICIDAD -> "#3498db";
            case GASOLINA -> "#e74c3c";
            case DIESEL -> "#34495e";
            case HIBRIDO -> "#27ae60";
        };
    }

    private String ajustarBrillo(String color, double factor) {
        // Simulación simple de ajuste de brillo
        return color;
    }

    private String obtenerInfoEspecifica() {
        if (automovil instanceof AutomovilElectricidad ae) {
            return String.format("🔋 Batería: %.1f kWh | Autonomía: %.0f km",
                    ae.getCapacidadBateria(), ae.getAutonomia());
        } else if (automovil instanceof AutomovilGasolina ag) {
            return String.format("⛽ Tanque: %.0f L | Cilindros: %d",
                    ag.getCapacidadTanque(), ag.getNumeroCilindros());
        } else if (automovil instanceof AutomovilDiesel ad) {
            return String.format("🛢️ Tanque: %.0f L | %s",
                    ad.getCapacidadTanque(),
                    ad.isTieneTurbo() ? "Turbo" : "Sin Turbo");
        } else if (automovil instanceof AutomovilHibrido ah) {
            return String.format("🔋 Híbrido | Autonomía eléctrica: %.0f km",
                    ah.getAutonomiaElectrica());
        }
        return "";
    }

    private void estilizarBoton(Button boton, String color) {
        boton.setStyle(String.format(
                "-fx-background-color: %s; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 13px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-padding: 10 15; " +
                        "-fx-background-radius: 8; " +
                        "-fx-cursor: hand;", color
        ));

        boton.setOnMouseEntered(e -> boton.setOpacity(0.8));
        boton.setOnMouseExited(e -> boton.setOpacity(1.0));
    }

    private void verDetalles() {
        DetalleVehiculoDialog dialogo = new DetalleVehiculoDialog(automovil);
        dialogo.showAndWait();
    }

    private void eliminarVehiculo() {
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar Eliminación");
        confirmacion.setHeaderText("¿Está seguro de eliminar este vehículo?");
        confirmacion.setContentText(automovil.getMarca() + " " + automovil.getModelo() + " " + automovil.getAño());

        confirmacion.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    boolean eliminado = controller.eliminarVehiculo(automovil.getId());
                    if (eliminado) {
                        mostrarExito("Vehículo eliminado correctamente");
                        if (onActualizar != null) {
                            onActualizar.run();
                        }
                    } else {
                        mostrarError("Error", "No se pudo eliminar el vehículo");
                    }
                } catch (Exception ex) {
                    mostrarError("Error", "Error al eliminar: " + ex.getMessage());
                }
            }
        });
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

    public void setOnActualizar(Runnable onActualizar) {
        this.onActualizar = onActualizar;
    }
}