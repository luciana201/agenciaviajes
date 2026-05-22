package com.luciana.agenciaviajes.models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Excursion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private int duracionDias;
    private double precioEuros;
    private LocalDate fechaSalida;
    private int plazas;

    @ManyToOne
    @JoinColumn(name = "destino_id")
    private Destino destino;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getDuracionDias() { return duracionDias; }
    public void setDuracionDias(int duracionDias) { this.duracionDias = duracionDias; }
    public double getPrecioEuros() { return precioEuros; }
    public void setPrecioEuros(double precioEuros) { this.precioEuros = precioEuros; }
    public LocalDate getFechaSalida() { return fechaSalida; }
    public void setFechaSalida(LocalDate fechaSalida) { this.fechaSalida = fechaSalida; }
    public int getPlazas() { return plazas; }
    public void setPlazas(int plazas) { this.plazas = plazas; }
    public Destino getDestino() { return destino; }
    public void setDestino(Destino destino) { this.destino = destino; }
}