package org.example.patronesautomovil.database;


import org.example.patronesautomovil.model.singleton.Comercial;
import java.sql.*;

public class ComercialDAO {
    private Connection connection;

    public ComercialDAO() throws SQLException {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    public void cargarComercial() throws SQLException {
        String sql = "SELECT * FROM comercial WHERE id = 1";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                Comercial comercial = Comercial.getInstance();
                comercial.setNombre(rs.getString("nombre"));
                comercial.setDireccion(rs.getString("direccion"));
                comercial.setEmail(rs.getString("email"));
                comercial.setTelefono(rs.getString("telefono"));
                comercial.setLogoUrl(rs.getString("logo_url"));
                comercial.setCiudad(rs.getString("ciudad"));
                comercial.setPais(rs.getString("pais"));
                comercial.setSitioWeb(rs.getString("sitio_web"));

                System.out.println("Informacion del comercial cargada desde BD");
            }
        }
    }

    public boolean actualizarComercial(Comercial comercial) throws SQLException {
        String sql = "UPDATE comercial SET nombre = ?, direccion = ?, email = ?, " +
                "telefono = ?, logo_url = ?, ciudad = ?, pais = ?, sitio_web = ? WHERE id = 1";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, comercial.getNombre());
            stmt.setString(2, comercial.getDireccion());
            stmt.setString(3, comercial.getEmail());
            stmt.setString(4, comercial.getTelefono());
            stmt.setString(5, comercial.getLogoUrl());
            stmt.setString(6, comercial.getCiudad());
            stmt.setString(7, comercial.getPais());
            stmt.setString(8, comercial.getSitioWeb());

            return stmt.executeUpdate() > 0;
        }
    }

    public Comercial obtenerComercial() {
        return Comercial.getInstance();
    }
}
