package com.ejemplo_semestral.principal.models.dto;

import lombok.Data;
@Data
public class InventarioDto {
    private Long inventarioid;
    private Long productoid;
    private int stock;
    private int precio;
}
