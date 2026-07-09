package com.sena.yamileth_almanza_aa3_ev01.model;

import jakarta.persistence.*;

/**
 * Entidad que representa un servicio en el sistema
 * Se mapea a la tabla "servicios" en la base de datos
 */
@Entity
@Table(name = "servicios")
public class Servicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(nullable = false)
    private double precio;

    @Column(nullable = false)
    private int duracionMinutos;

    /**
     * Constructor vacío requerido por JPA
     */
    public Servicio() {}

    /**
     * Constructor con datos completos del servicio
     * @param nombre Nombre del servicio
     * @param descripcion Detalle del servicio
     * @param precio Valor económico
     * @param duracionMinutos Tiempo estimado de realización
     */
    public Servicio(String nombre, String descripcion, double precio, int duracionMinutos) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.duracionMinutos = duracionMinutos;
    }

    /** @return Identificador único */
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    /** @return Nombre del servicio */
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    /** @return Descripción del servicio */
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    /** @return Precio del servicio */
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    /** @return Duración en minutos */
    public int getDuracionMinutos() { return duracionMinutos; }
    public void setDuracionMinutos(int duracionMinutos) { this.duracionMinutos = duracionMinutos; }

    @Override
    public String toString() {
        return "Servicio [id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion 
            + ", precio=" + precio + ", duracionMinutos=" + duracionMinutos + "]";
    }
}