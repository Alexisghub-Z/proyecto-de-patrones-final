// src/main/java/org/example/patronesautomovil/view/composite/CrearGrupoFlotaDialog.java
package org.example.patronesautomovil.view.composite;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import org.example.patronesautomovil.model.composite.ComponenteFlota;
import org.example.patronesautomovil.model.composite.GrupoFlota;
import org.example.patronesautomovil.model.factorymethod.ClienteEmpresa;

import java.util.HashMap;
import java.util.Map;

public class CrearGrupoFlotaDialog extends Dialog<Map<String, String>> {
    private TextField txtNombre;
    private Label lblPadre;
    private ClienteEmpresa empresa;
    private TreeItem<ComponenteFlota> padreSeleccionado;

    public CrearGrupoFlotaDialog(ClienteEmpresa empresa, TreeItem<ComponenteFlota> padreSeleccionado) {
        this.empresa = empresa;
        this.padreSeleccionado = padreSeleccionado;

        inicializarDialogo();
    }

    private void inicializarDialogo() {
        setTitle("Crear Nuevo Grupo de Flota");
        setHeaderText("Crear un nuevo grupo para organizar vehículos");

        VBox contenedor = new VBox(20);
        contenedor.setPadding(new Insets(20));
        contenedor.setPrefWidth(450);

        // Info de la empresa
        Label lblEmpresa = new Label("Empresa: " + empresa.getNombreCompleto());
        lblEmpresa.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #27ae60;");

        // Grid de campos
        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setPadding(new Insets(15));
        grid.setStyle("-fx-background-color: #f8f9fa; -fx-background-radius: 10;");

        // Nombre del grupo
        Label lblNombreLabel = new Label("Nombre del Grupo:");
        lblNombreLabel.setStyle("-fx-font-weight: bold;");

        txtNombre = new TextField();
        txtNombre.setPromptText("Ej: Flota Norte, Vehículos Región Centro...");
        txtNombre.setPrefWidth(300);

        grid.add(lblNombreLabel, 0, 0);
        grid.add(txtNombre, 1, 0);

        // Padre (si existe)
        Label lblPadreLabel = new Label("Padre:");
        lblPadreLabel.setStyle("-fx-font-weight: bold;");

        String textoPadre;
        if (padreSeleccionado != null && padreSeleccionado.getValue() instanceof GrupoFlota grupo) {
            textoPadre = grupo.getNombre() + " (subgrupo)";
        } else {
            textoPadre = "Raíz (grupo principal)";
        }

        lblPadre = new Label(textoPadre);
        lblPadre.setStyle("-fx-text-fill: #7f8c8d;");

        grid.add(lblPadreLabel, 0, 1);
        grid.add(lblPadre, 1, 1);

        // Info adicional
        Label lblInfo = new Label(
                "Los grupos permiten organizar vehículos en una estructura jerárquica.\n" +
                        "Puede crear subgrupos dentro de otros grupos."
        );
        lblInfo.setStyle("-fx-font-size: 11px; -fx-text-fill: #7f8c8d; " +
                "-fx-background-color: #e8f5e9; -fx-padding: 10; " +
                "-fx-background-radius: 8;");
        lblInfo.setWrapText(true);

        contenedor.getChildren().addAll(lblEmpresa, grid, lblInfo);

        getDialogPane().setContent(contenedor);

        ButtonType btnCrear = new ButtonType("Crear", ButtonBar.ButtonData.OK_DONE);
        getDialogPane().getButtonTypes().addAll(btnCrear, ButtonType.CANCEL);

        // Validación
        Button botonCrear = (Button) getDialogPane().lookupButton(btnCrear);
        botonCrear.setDisable(true);

        txtNombre.textProperty().addListener((obs, oldVal, newVal) -> {
            botonCrear.setDisable(newVal.trim().isEmpty());
        });

        // Resultado
        setResultConverter(dialogButton -> {
            if (dialogButton == btnCrear) {
                Map<String, String> resultado = new HashMap<>();
                resultado.put("nombre", txtNombre.getText().trim());

                if (padreSeleccionado != null && padreSeleccionado.getValue() instanceof GrupoFlota grupo) {
                    resultado.put("padreId", grupo.getId());
                } else {
                    resultado.put("padreId", null);
                }

                return resultado;
            }
            return null;
        });
    }
}