package com.aguardientelider.controller;

import com.aguardientelider.util.PdfGeneratorUtil;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/factura")
public class FacturaController {

    @PostMapping("/generar")
    public ResponseEntity<byte[]> generarFactura(@RequestBody Map<String, Object> request) {
        try {
            // Extraer datos con manejo de tipos
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> items = (List<Map<String, Object>>) request.get("items");
            Object totalObj = request.get("total");
            double total = 0.0;

            if (totalObj instanceof Integer) {
                total = ((Integer) totalObj).doubleValue();
            } else if (totalObj instanceof Double) {
                total = (Double) totalObj;
            } else if (totalObj instanceof Long) {
                total = ((Long) totalObj).doubleValue();
            }

            String tipoEntrega = (String) request.get("tipoEntrega");
            String direccion = (String) request.get("direccion");

            // Generar PDF con nombre fijo
            byte[] pdf = PdfGeneratorUtil.generateInvoice(
                    "Cliente",  // Nombre fijo
                    items,
                    total,
                    tipoEntrega,
                    direccion
            );

            // Configurar respuesta
            HttpHeaders headers = new HttpHeaders();
            headers.add("Content-Disposition", "attachment; filename=factura_aguardiente_lider.pdf");
            headers.add("Content-Type", "application/pdf");

            return new ResponseEntity<>(pdf, headers, HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}