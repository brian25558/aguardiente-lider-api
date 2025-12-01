package com.aguardientelider.service.impl;

import com.aguardientelider.dto.request.LoginRequest;
import com.aguardientelider.dto.request.RegistroRequest;
import com.aguardientelider.model.Cliente;
import com.aguardientelider.model.Rol;
import com.aguardientelider.repository.ClienteRepository;
import com.aguardientelider.security.JwtService;
import com.aguardientelider.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @Override
    public String login(LoginRequest request) {
        Cliente cliente = clienteRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Email no registrado. Por favor, regístrate primero."));

        if (!passwordEncoder.matches(request.getPassword(), cliente.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        return jwtService.generateToken(cliente.getEmail());
    }

    @Override
    public Cliente registro(RegistroRequest request) {
        // Validación adicional: nombre debe tener al menos 2 palabras
        String[] palabras = request.getNombre().trim().split("\\s+");
        if (palabras.length < 2) {
            throw new RuntimeException("El nombre debe contener al menos dos palabras (nombre y apellido)");
        }

        // Validar que no haya palabras repetidas consecutivas
        for (int i = 0; i < palabras.length - 1; i++) {
            if (palabras[i].equalsIgnoreCase(palabras[i + 1])) {
                throw new RuntimeException("El nombre no puede contener palabras repetidas consecutivas");
            }
        }

        // Verificar si el email ya está registrado
        if (clienteRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("El email ya está registrado");
        }

        Cliente cliente = new Cliente();
        cliente.setNombre(request.getNombre());
        cliente.setEmail(request.getEmail());
        cliente.setPassword(passwordEncoder.encode(request.getPassword()));
        cliente.setTelefono(request.getTelefono());
        cliente.setRol(request.getRol() != null ? request.getRol() : Rol.CLIENTE);

        return clienteRepository.save(cliente);
    }
}