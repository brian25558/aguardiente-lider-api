package com.aguardientelider.service;

import com.aguardientelider.model.Producto;
import java.util.List;
import java.util.Optional;

public interface ProductoService {
    List<Producto> listarTodos();
    Optional<Producto> findByPresentacion(String presentacion);
}