package com.aguardientelider.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "ventas")
@Data
public class Venta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime fecha;
    private Double total;
    private String estado; // "completada", "cancelada"
    private String metodoPago;
    private String tipoEntrega;
    private String direccionEntrega;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;
}