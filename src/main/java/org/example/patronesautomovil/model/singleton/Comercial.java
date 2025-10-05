package org.example.patronesautomovil.model.singleton;


/**
 * Comercial - Patrón Singleton CORRECTO
 * Asegura que solo existe una instancia de la información del comercial
 */
public class Comercial {
    private static Comercial instance = null;  // ✓ Sin asterisco

    private String nombre;
    private String direccion;
    private String email;
    private String telefono;
    private String logoUrl;
    private String ciudad;
    private String pais;
    private String sitioWeb;

    /**
     * Constructor privado - Solo accesible desde getInstance()
     */
    private Comercial() {  // ✓ Constructor privado
        this.nombre = "AutoVentas Premium";
        this.direccion = "Av. Principal 123, Centro";
        this.email = "ventas@autopremium.com";
        this.telefono = "+52-951-555-0100";
        this.ciudad = "Oaxaca";
        this.pais = "México";
        this.sitioWeb = "www.autopremium.com";
    }

    /**
     * Método getInstance - Patrón Singleton
     * @return La única instancia de Comercial
     */
    public static Comercial getInstance() {  // ✓ getInstance() en minúscula
        if (instance == null) {  // ✓ instance sin guion bajo ni asterisco
            instance = new Comercial();
        }
        return instance;
    }

    /**
     * Muestra la información del comercial
     */
    public void visualiza() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Dirección: " + direccion);
        System.out.println("Ciudad: " + ciudad + ", " + pais);
        System.out.println("Email: " + email);
        System.out.println("Teléfono: " + telefono);
        System.out.println("Web: " + sitioWeb);
    }

    public String obtenerEncabezado() {
        return String.format("""
            ═══════════════════════════════════════════
            %s
            %s
            %s, %s
            Tel: %s | Email: %s
            %s
            ═══════════════════════════════════════════
            """, nombre, direccion, ciudad, pais, telefono, email, sitioWeb);
    }

    public String obtenerPiePagina() {
        return String.format("\n%s - %s | %s", nombre, telefono, email);
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getLogoUrl() { return logoUrl; }
    public void setLogoUrl(String logoUrl) { this.logoUrl = logoUrl; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }
    public String getSitioWeb() { return sitioWeb; }
    public void setSitioWeb(String sitioWeb) { this.sitioWeb = sitioWeb; }

    @Override
    public String toString() {
        return String.format("%s - %s, %s", nombre, ciudad, pais);
    }
}