// src/main/java/com/ejemplo_semestral/principal/service/InventarioService.java
package com.ejemplo_semestral.principal.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.ejemplo_semestral.principal.models.Inventario;
import com.ejemplo_semestral.principal.models.entity.InventarioEntity;
import com.ejemplo_semestral.principal.repository.InventarioRepository;

@Service
@Transactional
public class InventarioService {

    @Autowired
    private InventarioRepository inventarioRepository;

    public List<Inventario> listarInventario() {
        return inventarioRepository.findAll().stream()
            .map(this::convertToModel)
            .toList();
    }

    public String agregarStock(Inventario inventario) {
        if (inventario.getProductoid() == null || inventario.getProductoid() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El ID del producto debe ser mayor que cero.");
        }
        if (inventario.getStock() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El stock no puede ser negativo.");
        }
        if (inventario.getPrecio() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El precio no puede ser negativo.");
        }
        if (inventarioRepository.existsByProductoid(inventario.getProductoid())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ya existe un producto con el ID " + inventario.getProductoid());
        }

        InventarioEntity entity = new InventarioEntity();
        entity.setInventarioid(null); // Dejar que la BD lo genere
        entity.setProductoid(inventario.getProductoid());
        entity.setStock(inventario.getStock());
        entity.setPrecio(inventario.getPrecio());

        inventarioRepository.save(entity);
        return "Stock agregado correctamente";
    }

    public String modificarStock(Inventario inventario) {
        if (inventario.getProductoid() == null || inventario.getProductoid() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El ID del producto debe ser mayor que cero.");
        }
        if (inventario.getStock() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El stock no puede ser negativo.");
        }
        if (inventario.getPrecio() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El precio no puede ser negativo.");
        }

        InventarioEntity existente = inventarioRepository.findByProductoid(inventario.getProductoid())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                "No se puede modificar porque el producto con ID " + inventario.getProductoid() + " no existe."));

        // Actualizar campos
        existente.setStock(inventario.getStock());
        existente.setPrecio(inventario.getPrecio());
        inventarioRepository.save(existente); // UPDATE
        return "Stock modificado correctamente";
    }

    public String eliminarStock(Long productoid) {
        if (!inventarioRepository.existsByProductoid(productoid)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontró el producto con ID " + productoid);
        }
        inventarioRepository.deleteByProductoid(productoid);
        return "Stock eliminado correctamente";
    }

    private Inventario convertToModel(InventarioEntity entity) {
        Inventario m = new Inventario();
        m.setInventarioid(entity.getInventarioid());
        m.setProductoid(entity.getProductoid());
        m.setStock(entity.getStock());
        m.setPrecio(entity.getPrecio());
        return m;
    }
}