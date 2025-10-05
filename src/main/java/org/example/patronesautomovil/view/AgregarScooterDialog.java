// src/main/java/org/example/patronesautomovil/view/AgregarScooterDialog.java
package org.example.patronesautomovil.view;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import org.example.patronesautomovil.controller.VehiculoController;
import org.example.patronesautomovil.model.Scooter;
import org.example.patronesautomovil.model.TipoEnergia;

public class AgregarScooterDialog extends Dialog<Boolean> {
    private VehiculoController controller;

    // Campos del formulario
    private ComboBox<TipoEnergia> cbTipoEnergia;
    private TextField txtMarca;
    private TextField txtModelo;
    private TextField txtColor;
    private Spinner<Integer> spnPotencia;
    private Spinner<Double> spnPrecio;
    private Spinner<Integer> spnAño;

    public AgregarScooterDialog(VehiculoController controller) {
        this.controller = controller;
        inicializarDialogo();
    }

    private void inicializarDialogo() {
        setTitle("Agregar Nuevo Scooter");
        setHeaderText("🛴 Complete la información del scooter");
        initModality(Modality.APPLICATION_MODAL);

        // Crear el formulario
        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setPadding(new Insets(20));
        grid.setPrefWidth(500);

        int row = 0;

        // Tipo de Energía
        Label lblTipoEnergia = new Label("Tipo de Energía:");
        lblTipoEnergia.setStyle("-fx-font-weight: bold;");
        cbTipoEnergia = new ComboBox<>();
        cbTipoEnergia.getItems().addAll(TipoEnergia.ELECTRICIDAD, TipoEnergia.GASOLINA);
        cbTipoEnergia.setValue(TipoEnergia.ELECTRICIDAD);
        cbTipoEnergia.setMaxWidth(Double.MAX_VALUE);
        grid.add(lblTipoEnergia, 0, row);
        grid.add(cbTipoEnergia, 1, row++);

        // Marca
        Label lblMarca = new Label("Marca:");
        lblMarca.setStyle("-fx-font-weight: bold;");
        txtMarca = new TextField();
        txtMarca.setPromptText("Ej: Xiaomi, Vespa, Honda...");
        grid.add(lblMarca, 0, row);
        grid.add(txtMarca, 1, row++);

        // Modelo
        Label lblModelo = new Label("Modelo:");
        lblModelo.setStyle("-fx-font-weight: bold;");
        txtModelo = new TextField();
        txtModelo.setPromptText("Ej: Mi Pro 2, Primavera 125...");
        grid.add(lblModelo, 0, row);
        grid.add(txtModelo, 1, row++);

        // Año
        Label lblAño = new Label("Año:");
        lblAño.setStyle("-fx-font-weight: bold;");
        spnAño = new Spinner<>(2010, 2026, 2024);
        spnAño.setEditable(true);
        spnAño.setMaxWidth(Double.MAX_VALUE);
        grid.add(lblAño, 0, row);
        grid.add(spnAño, 1, row++);

        // Color
        Label lblColor = new Label("Color:");
        lblColor.setStyle("-fx-font-weight: bold;");
        txtColor = new TextField();
        txtColor.setPromptText("Ej: Negro, Blanco, Rojo...");
        grid.add(lblColor, 0, row);
        grid.add(txtColor, 1, row++);

        // Potencia
        Label lblPotencia = new Label("Potencia (CV):");
        lblPotencia.setStyle("-fx-font-weight: bold;");
        spnPotencia = new Spinner<>(1, 50, 10, 1);
        spnPotencia.setEditable(true);
        spnPotencia.setMaxWidth(Double.MAX_VALUE);
        grid.add(lblPotencia, 0, row);
        grid.add(spnPotencia, 1, row++);

        // Precio
        Label lblPrecio = new Label("Precio ($):");
        lblPrecio.setStyle("-fx-font-weight: bold;");
        spnPrecio = new Spinner<>(100.0, 10000.0, 500.0, 50.0);
        spnPrecio.setEditable(true);
        spnPrecio.setMaxWidth(Double.MAX_VALUE);
        grid.add(lblPrecio, 0, row);
        grid.add(spnPrecio, 1, row++);

        // Separador
        Separator separator = new Separator();
        grid.add(separator, 0, row++, 2, 1);

        // Información adicional
        Label lblInfo = new Label("ℹ️ Los valores específicos (batería, tanque, autonomía) se asignarán automáticamente según el tipo de energía seleccionado.");
        lblInfo.setStyle("-fx-font-size: 11px; -fx-text-fill: #7f8c8d; -fx-wrap-text: true;");
        lblInfo.setWrapText(true);
        lblInfo.setMaxWidth(450);
        grid.add(lblInfo, 0, row++, 2, 1);

        // Ejemplos según tipo de energía
        VBox ejemplosBox = new VBox(5);
        ejemplosBox.setPadding(new Insets(10));
        ejemplosBox.setStyle("-fx-background-color: #ecf0f1; -fx-background-radius: 8;");

        Label lblEjemplos = new Label("💡 Ejemplos de valores:");
        lblEjemplos.setStyle("-fx-font-weight: bold; -fx-font-size: 12px;");

        Label lblEjemploElectrico = new Label("• Eléctrico: Potencia 5-15 CV, Precio $500-$3000");
        lblEjemploElectrico.setStyle("-fx-font-size: 11px;");

        Label lblEjemploGasolina = new Label("• Gasolina: Potencia 10-20 CV, Precio $2000-$6000");
        lblEjemploGasolina.setStyle("-fx-font-size: 11px;");

        ejemplosBox.getChildren().addAll(lblEjemplos, lblEjemploElectrico, lblEjemploGasolina);
        grid.add(ejemplosBox, 0, row++, 2, 1);

        getDialogPane().setContent(grid);

        // Botones
        ButtonType btnGuardar = new ButtonType("Guardar", ButtonBar.ButtonData.OK_DONE);
        ButtonType btnCancelar = new ButtonType("Cancelar", ButtonBar.ButtonData.CANCEL_CLOSE);
        getDialogPane().getButtonTypes().addAll(btnGuardar, btnCancelar);

        // Estilizar botones
        Button btnGuardarNode = (Button) getDialogPane().lookupButton(btnGuardar);
        btnGuardarNode.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; " +
                "-fx-font-weight: bold; -fx-padding: 10 20;");

        // Validación y acción del botón Guardar
        btnGuardarNode.setOnAction(e -> {
            if (validarCampos()) {
                guardarScooter();
            } else {
                e.consume(); // Prevenir que se cierre el diálogo
            }
        });

        // Resultado del diálogo
        setResultConverter(dialogButton -> {
            return dialogButton == btnGuardar;
        });
    }

    private boolean validarCampos() {
        StringBuilder errores = new StringBuilder();

        if (txtMarca.getText().trim().isEmpty()) {
            errores.append("- La marca es obligatoria\n");
        }
        if (txtModelo.getText().trim().isEmpty()) {
            errores.append("- El modelo es obligatorio\n");
        }
        if (txtColor.getText().trim().isEmpty()) {
            errores.append("- El color es obligatorio\n");
        }

        // Validación de potencia para scooter
        if (spnPotencia.getValue() < 1 || spnPotencia.getValue() > 50) {
            errores.append("- La potencia debe estar entre 1 y 50 CV para scooters\n");
        }

        // Validación de precio
        if (spnPrecio.getValue() < 100) {
            errores.append("- El precio debe ser mayor a $100\n");
        }

        if (errores.length() > 0) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Campos incompletos o inválidos");
            alert.setHeaderText("Por favor corrija los siguientes campos:");
            alert.setContentText(errores.toString());
            alert.showAndWait();
            return false;
        }

        return true;
    }

    private void guardarScooter() {
        try {
            // Crear el scooter usando el patrón Abstract Factory
            Scooter nuevoScooter = controller.crearScooter(
                    cbTipoEnergia.getValue(),
                    txtModelo.getText().trim(),
                    txtColor.getText().trim(),
                    spnPotencia.getValue(),
                    spnPrecio.getValue(),
                    txtMarca.getText().trim(),
                    spnAño.getValue()
            );

            // Guardar en la base de datos
            boolean guardado = controller.guardarScooter(nuevoScooter);

            if (guardado) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Éxito");
                alert.setHeaderText(null);
                alert.setContentText("🛴 Scooter agregado correctamente");
                alert.showAndWait();
                close();
            } else {
                throw new Exception("No se pudo guardar en la base de datos");
            }

        } catch (Exception ex) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Error al guardar el scooter");
            alert.setContentText(ex.getMessage());
            alert.showAndWait();
        }
    }
}