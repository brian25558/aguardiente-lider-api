package com.aguardientelider.service.impl;

import com.aguardientelider.model.Producto;
import com.aguardientelider.repository.ProductoRepository;
import com.aguardientelider.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Override
    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    @Override
    public Optional<Producto> findByPresentacion(String presentacion) {
        return productoRepository.findByPresentacion(presentacion);
    }
}