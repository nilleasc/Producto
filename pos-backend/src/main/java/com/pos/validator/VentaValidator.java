package com.pos.validator;

import java.util.Map;

public class VentaValidator {

    /**
     * Valida la estructura de una venta según el contrato del spec (design.md).
     * Campos obligatorios: "total" (numérico) e "items" (lista de productos).
     *
     * @throws IllegalArgumentException si la venta es nula o falta un campo obligatorio
     */
    public void validarVenta(Map<String, Object> ventaMap) throws IllegalArgumentException {
        if (ventaMap == null) {
            throw new IllegalArgumentException("La estructura de la venta es nula.");
        }

        if (!ventaMap.containsKey("total")) {
            throw new IllegalArgumentException("Falta el campo 'total' en la venta.");
        }

        try {
            Double.parseDouble(String.valueOf(ventaMap.get("total")));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El campo 'total' debe ser un número válido.");
        }

        if (!ventaMap.containsKey("items")) {
            throw new IllegalArgumentException("Falta el campo 'items' en la venta.");
        }
    }
}
