package com.ejemplo_semestral.principal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.ejemplo_semestral.principal.models.Inventario;
import com.ejemplo_semestral.principal.repository.InventarioRepository;
import com.ejemplo_semestral.principal.service.InventarioService;

@ExtendWith(MockitoExtension.class)
public class PrincipalApplicationTests {

    @Mock
    private InventarioRepository inventarioRepository;

    @InjectMocks
    private InventarioService inventarioService;

    
}