package com.aguardientelider;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EntityScan("com.aguardientelider.model") // <-- Escanea entidades en el paquete model
// <-- Escanea componentes en el paquete principal
public class AguardienteLiderApplication {
    public static void main(String[] args) {
        SpringApplication.run(AguardienteLiderApplication.class, args);
    }
}