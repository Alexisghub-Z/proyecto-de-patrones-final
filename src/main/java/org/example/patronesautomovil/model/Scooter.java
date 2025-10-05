// src/main/java/org/example/patronesautomovil/model/Scooter.java
package org.example.patronesautomovil.model;

import org.example.patronesautomovil.util.VehiculoException;
import org.example.patronesautomovil.util.Validador;
import java.time.LocalDate;
import java.util.UUID;

public abstract class Scooter {
    protected String imagenUrl;
    protected String id;
    protected String modelo;
    protected String color;
    protected int potencia;
    protected TipoEnergia tipoEnergia;
    protected double precio;
    protected int año;
    protected EstadoVehiculo estado;
    protected LocalDate fechaRegistro;
    protected String marca;
    protected int kilometraje;

    public Scooter(String modelo, String color, int potencia, double precio,
                   String marca, int año) throws VehiculoException {

        if (!Validador.validarModelo(modelo)) {
            throw new VehiculoException("Modelo inválido");
        }
        if (!Validador.validarColor(color)) {
            throw new VehiculoException("Color inválido");
        }
        if (!Validador.validarPotencia(potencia)) {
            throw new VehiculoException("Potencia inválida");
        }
        if (!Validador.validarPrecio(precio)) {
            throw new VehiculoException("Precio inválido");
        }
        if (!Validador.validarMarca(marca)) {
            throw new VehiculoException("Marca inválida");
        }
        if (!Validador.validarAño(año)) {
            throw new VehiculoException("Año inválido");
        }

        this.id = UUID.randomUUID().toString();
        this.modelo = modelo;
        this.color = color;
        this.potencia = potencia;
        this.precio = precio;
        this.marca = marca;
        this.año = año;
        this.estado = EstadoVehiculo.DISPONIBLE;
        this.fechaRegistro = LocalDate.now();
        this.kilometraje = 0;
    }

    public abstract void mostrarCaracteristicas();
    public abstract double calcularConsumo();

    // Getters
    public String getId() { return id; }
    public String getModelo() { return modelo; }
    public String getColor() { return color; }
    public int getPotencia() { return potencia; }
    public TipoEnergia getTipoEnergia() { return tipoEnergia; }
    public double getPrecio() { return precio; }
    public int getAño() { return año; }
    public EstadoVehiculo getEstado() { return estado; }
    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public String getMarca() { return marca; }
    public int getKilometraje() { return kilometraje; }

    // Setters
    public void setId(String id) { this.id = id; }
    public void setEstado(EstadoVehiculo estado) { this.estado = estado; }
    public void setKilometraje(int kilometraje) { this.kilometraje = kilometraje; }



    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }

    @Override
    public String toString() {
        return String.format("%s %s %d | %s | $%,.2f",
                marca, modelo, año, tipoEnergia.getDescripcion(), precio);
    }
}