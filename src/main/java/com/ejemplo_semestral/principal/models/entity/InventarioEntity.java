package com.ejemplo_semestral.principal.models.entity;
import jakarta.persistence.*;
import lombok.Data;
@Entity
@Table(name = "inventario",
       uniqueConstraints = @UniqueConstraint(name = "uk_inventario_producto", columnNames = "producto_id"))
@Data
public class InventarioEntity {
    @Id
    @SequenceGenerator(name = "INVENTARIO_SEQ_GEN", sequenceName = "INVENTARIO_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "INVENTARIO_SEQ_GEN")
    @Column(name = "inventario_id")
    private Long inventarioid;           // Wrapper para permitir null
    @Column(name = "producto_id", nullable = false)
    private Long productoid;             // Wrapper y único (según negocio)
    @Column(name = "stock", nullable = false)
    private Integer stock;
    @Column(name = "precio", nullable = false)
    private Integer precio;
}
