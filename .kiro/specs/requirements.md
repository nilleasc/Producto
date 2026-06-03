# Requisitos del Sistema POS Serverless

## Requisitos Funcionales

* **RF-01: Listar Productos**: El sistema debe recuperar y retornar todos los productos disponibles en el inventario para el uso del cajero.
* **RF-02: Registrar Venta**: El sistema debe permitir almacenar una venta de manera síncrona/asíncrona impactando el histórico en la base de datos.

## Criterios de Aceptación (Casos de Prueba)

1. **GET /productos (Éxito)**: Si existen productos en la tabla, retorna un código HTTP 200 y un JSON array con los datos.
2. **GET /productos (Tabla Vacía)**: Si no hay productos registrados, retorna HTTP 200 y un array vacío `[]`.
3. **POST /ventas (Éxito)**: Con un body válido, guarda la transacción en DynamoDB y retorna un HTTP 201 junto al ID generado.
4. **POST /ventas (Error - Body Inválido)**: Si faltan campos obligatorios o el formato es incorrecto, retorna HTTP 400 Bad Request.
