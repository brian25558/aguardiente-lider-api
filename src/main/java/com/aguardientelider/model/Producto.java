package com.aguardientelider.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "productos")
@Data
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String volumen;
    private Double precio;
    private Integer stock;
    private String presentacion; // "medio", "litro", "litroymedio", "doslitros"

    // Constructor con todos los campos (sin ID, porque se genera automáticamente)
    public Producto(String nombre, String volumen, Double precio, Integer stock, String presentacion) {
        this.nombre = nombre;
        this.volumen = volumen;
        this.precio = precio;
        this.stock = stock;
        this.presentacion = presentacion;
    }

    // Constructor vacío (necesario para JPA)
    public Producto() {}
}