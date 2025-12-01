package com.aguardientelider.util;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.properties.UnitValue;

import java.io.ByteArrayOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

public class PdfGeneratorUtil {

    public static byte[] generateInvoice(
            String clienteNombre,
            List<Map<String, Object>> items,
            double total,
            String tipoEntrega,
            String direccion) throws Exception {

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(out);
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf);

        // Título
        document.add(new Paragraph("FACTURA - AGUARDIENTE LÍDER ONLINE")
                .setBold()
                .setFontSize(16));
        document.add(new Paragraph(" "));

        // Información del cliente
        document.add(new Paragraph("Cliente: " + clienteNombre));
        document.add(new Paragraph("Fecha: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))));
        document.add(new Paragraph(" "));

        // Tabla de productos
        float[] columnWidths = {3, 1, 2, 2};
        Table table = new Table(UnitValue.createPercentArray(columnWidths));
        table.setWidth(UnitValue.createPercentValue(100));

        table.addHeaderCell(new Cell().add(new Paragraph("Producto").setBold()));
        table.addHeaderCell(new Cell().add(new Paragraph("Cant.").setBold()));
        table.addHeaderCell(new Cell().add(new Paragraph("Precio").setBold()));
        table.addHeaderCell(new Cell().add(new Paragraph("Subtotal").setBold()));

        for (Map<String, Object> item : items) {
            table.addCell(item.get("nombre").toString());
            table.addCell(item.get("cantidad").toString());

            // Convertir precio y subtotal a Double
            double precio = 0.0;
            if (item.get("precio") instanceof Integer) {
                precio = ((Integer) item.get("precio")).doubleValue();
            } else if (item.get("precio") instanceof Double) {
                precio = (Double) item.get("precio");
            }

            double subtotal = 0.0;
            if (item.get("subtotal") instanceof Integer) {
                subtotal = ((Integer) item.get("subtotal")).doubleValue();
            } else if (item.get("subtotal") instanceof Double) {
                subtotal = (Double) item.get("subtotal");
            }

            table.addCell("$" + String.format("%,.0f", precio));
            table.addCell("$" + String.format("%,.0f", subtotal));
        }

        document.add(table);
        document.add(new Paragraph(" "));

        // Total
        document.add(new Paragraph("TOTAL A PAGAR: $" + String.format("%,.0f", total)).setBold());
        document.add(new Paragraph(" "));

        // Entrega
        document.add(new Paragraph("FORMA DE ENTREGA: " + (tipoEntrega.equals("domicilio") ? "Domicilio" : "Recoger en tienda")));
        if ("domicilio".equals(tipoEntrega) && direccion != null && !direccion.trim().isEmpty()) {
            document.add(new Paragraph("Dirección: " + direccion));
        }
        document.add(new Paragraph(" "));

        // Promoción
        boolean tienePromocion = items.stream()
                .anyMatch(item -> item.get("nombre").toString().contains("GRATIS"));
        if (tienePromocion) {
            document.add(new Paragraph("🎉 ¡Gracias por tu compra! Por comprar 2 botellas de 2L, te regalamos 1 de medio litro."));
        }

        document.add(new Paragraph(" "));
        document.add(new Paragraph("¡Gracias por preferir Aguardiente Líder!").setTextAlignment(com.itextpdf.layout.properties.TextAlignment.CENTER));

        document.close();
        return out.toByteArray();
    }
}