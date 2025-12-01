package com.aguardientelider.service;

import com.aguardientelider.dto.request.LoginRequest;
import com.aguardientelider.dto.request.RegistroRequest;
import com.aguardientelider.model.Cliente;

public interface AuthService {
    String login(LoginRequest request);
    Cliente registro(RegistroRequest request);
}