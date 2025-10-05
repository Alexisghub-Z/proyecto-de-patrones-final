package org.example.patronesautomovil.view.builder;


import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import org.example.patronesautomovil.model.builder.FormatoDocumento;

/**
 * Diálogo para seleccionar el formato de documentación
 */
public class SelectorFormatoDialog extends Dialog<FormatoDocumento> {
    private ToggleGroup grupoFormato;
    private CheckBox chkIncluirFactura;

    public SelectorFormatoDialog() {
        inicializarUI();
    }

    private void inicializarUI() {
        setTitle("Seleccionar Formato de Documentacion");
        setHeaderText("Patron Builder - Elija el formato para generar la documentacion");

        VBox content = new VBox(20);
        content.setPadding(new Insets(20));
        content.setAlignment(Pos.CENTER_LEFT);

        // Grupo de formatos
        Label lblFormato = new Label("Formato de salida:");
        lblFormato.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        grupoFormato = new ToggleGroup();

        RadioButton rbHtml = new RadioButton("HTML - Pagina web interactiva");
        rbHtml.setToggleGroup(grupoFormato);
        rbHtml.setUserData(FormatoDocumento.HTML);
        rbHtml.setSelected(true);
        rbHtml.setStyle("-fx-font-size: 13px;");

        RadioButton rbPdf = new RadioButton("PDF - Documento portable");
        rbPdf.setToggleGroup(grupoFormato);
        rbPdf.setUserData(FormatoDocumento.PDF);
        rbPdf.setStyle("-fx-font-size: 13px;");

        VBox formatosBox = new VBox(10);
        formatosBox.setPadding(new Insets(10, 0, 10, 20));
        formatosBox.getChildren().addAll(rbHtml, rbPdf);

        // Opciones adicionales
        Separator separador = new Separator();

        Label lblOpciones = new Label("Opciones:");
        lblOpciones.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        chkIncluirFactura = new CheckBox("Incluir factura con IVA");
        chkIncluirFactura.setSelected(true);
        chkIncluirFactura.setStyle("-fx-font-size: 13px;");

        VBox opcionesBox = new VBox(10);
        opcionesBox.setPadding(new Insets(10, 0, 10, 20));
        opcionesBox.getChildren().add(chkIncluirFactura);

        // Info adicional
        Label lblInfo = new Label("La documentacion incluira:\n" +
                "- Orden de Pedido\n" +
                "- Solicitud de Matriculacion\n" +
                "- Certificado de Cesion\n" +
                "- Factura (opcional)");
        lblInfo.setStyle("-fx-font-size: 11px; -fx-text-fill: #7f8c8d; " +
                "-fx-background-color: #ecf0f1; -fx-padding: 10; -fx-background-radius: 5;");

        content.getChildren().addAll(
                lblFormato, formatosBox,
                separador,
                lblOpciones, opcionesBox,
                separador,
                lblInfo
        );

        getDialogPane().setContent(content);
        getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        setResultConverter(button -> {
            if (button == ButtonType.OK) {
                return (FormatoDocumento) grupoFormato.getSelectedToggle().getUserData();
            }
            return null;
        });
    }

    public boolean incluirFactura() {
        return chkIncluirFactura.isSelected();
    }
}
