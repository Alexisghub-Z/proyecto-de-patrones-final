package org.example.patronesautomovil.database;


import org.example.patronesautomovil.model.prototype.*;
import org.example.patronesautomovil.model.builder.FormatoDocumento;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DocumentoDAO {
    private Connection connection;

    public DocumentoDAO() throws SQLException {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    public boolean guardarDocumento(String pedidoId, Documento documento, FormatoDocumento formato)
            throws SQLException {
        String sql = "INSERT INTO documentos (id, pedido_id, tipo_documento, formato, contenido) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, documento.getId());
            stmt.setString(2, pedidoId);
            stmt.setString(3, documento.getTipoDocumento().name());
            stmt.setString(4, formato.name());
            stmt.setString(5, documento.getContenido());

            return stmt.executeUpdate() > 0;
        }
    }

    public boolean guardarDocumentacion(String pedidoId, Documentacion documentacion,
                                        FormatoDocumento formato) throws SQLException {
        int documentosGuardados = 0;

        for (Documento doc : documentacion.getDocumentos()) {
            if (guardarDocumento(pedidoId, doc, formato)) {
                documentosGuardados++;
            }
        }

        System.out.println("Documentos guardados: " + documentosGuardados +
                " de " + documentacion.cantidadDocumentos());

        return documentosGuardados == documentacion.cantidadDocumentos();
    }

    public List<Documento> obtenerDocumentosPorPedido(String pedidoId) throws SQLException {
        List<Documento> documentos = new ArrayList<>();
        String sql = "SELECT * FROM documentos WHERE pedido_id = ? ORDER BY fecha_generacion";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, pedidoId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Documento doc = construirDocumentoDesdeResultSet(rs);
                    if (doc != null) {
                        documentos.add(doc);
                    }
                }
            }
        }

        return documentos;
    }

    private Documento construirDocumentoDesdeResultSet(ResultSet rs) throws SQLException {
        String tipoDocumento = rs.getString("tipo_documento");
        String contenido = rs.getString("contenido");

        Documento doc = null;

        switch (tipoDocumento) {
            case "ORDEN_PEDIDO":
                doc = new OrdenPedido();
                break;
            case "SOLICITUD_MATRICULACION":
                doc = new SolicitudMatriculacion();
                break;
            case "CERTIFICADO_CESION":
                doc = new CertificadoCesion();
                break;
            case "FACTURA":
                doc = new Factura();
                break;
        }

        if (doc != null) {
            doc.rellena(contenido);
        }

        return doc;
    }

    public boolean eliminarDocumentosPorPedido(String pedidoId) throws SQLException {
        String sql = "DELETE FROM documentos WHERE pedido_id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, pedidoId);
            return stmt.executeUpdate() > 0;
        }
    }

    public int contarDocumentosPorTipo(TipoDocumento tipo) throws SQLException {
        String sql = "SELECT COUNT(*) as total FROM documentos WHERE tipo_documento = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, tipo.name());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total");
                }
            }
        }

        return 0;
    }
}
