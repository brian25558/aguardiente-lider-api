package com.aguardientelider.config;

import com.aguardientelider.model.Producto;
import com.aguardientelider.repository.ProductoRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DataLoader {

    @Autowired
    private ProductoRepository productoRepository;

    @PostConstruct
    public void cargarProductos() {
        if (productoRepository.count() == 0) {
            // Precios actualizados y presentaciones en litros
            productoRepository.save(new Producto("Líder 0.5L", "0.5L", 30000.0, 100, "medio"));
            productoRepository.save(new Producto("Líder 1.0L", "1.0L", 60000.0, 100, "litro"));
            productoRepository.save(new Producto("Líder 1.5L", "1.5L", 90000.0, 100, "litroymedio"));
            productoRepository.save(new Producto("Líder 2.0L", "2.0L", 120000.0, 100, "doslitros"));
        }
    }
}