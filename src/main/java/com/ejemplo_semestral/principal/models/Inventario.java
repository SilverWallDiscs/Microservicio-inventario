package com.ejemplo_semestral.principal.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Inventario {
    private Long inventarioid;
    private Long productoid;
    private int stock;
    private int precio;
}