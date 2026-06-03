# Diseño Arquitectónico y Contratos de Datos

## 🗄️ Estructura de Tablas (Amazon DynamoDB)

### Tabla: pos-productos
* **Partition Key (PK)**: `id` (String)
* **Atributos**: `nombre` (String), `precio` (Number), `stock` (Number)

### Tabla: pos-ventas
* **Partition Key (PK)**: `id` (String)
* **Atributos**: `fecha` (String), `productos` (List), `total` (Number), `terminalId` (String)

## 🌐 Contratos de los Endpoints (API Gateway)

### 1. GET /productos

* **Respuesta Exitosa (200 OK)**:
```json
[
  { "id": "PROD-001", "nombre": "Café Premium", "precio": 3.50, "stock": 50 }
]
```
* **Respuesta Tabla Vacía (200 OK)**:
```json
[]
```

### 2. POST /ventas

* **Request Body**:
```json
{
  "productos": [{ "id": "PROD-001", "nombre": "Café Premium", "cantidad": 2, "precio": 3.50 }],
  "total": 7.00,
  "terminalId": "TERMINAL-01"
}
```
* **Respuesta Exitosa (201 Created)**:
```json
{
  "id": "VENTA-uuid-generado",
  "fecha": "2026-06-03T17:00:00Z",
  "total": 7.00
}
```
* **Respuesta Error (400 Bad Request)**:
```json
{
  "error": "Bad Request",
  "message": "Los campos 'productos', 'total' y 'terminalId' son obligatorios."
}
```

## 🏗️ Diagrama de Arquitectura

```
Cliente (Frontend)
       │
       ▼
 API Gateway (REST)
  ├── GET  /productos  ──▶  Lambda: ObtenerProductosFunction  ──▶  DynamoDB: pos-productos
  └── POST /ventas     ──▶  Lambda: CrearVentaFunction        ──▶  DynamoDB: pos-ventas
```

## ⚙️ Tecnologías

| Componente      | Tecnología              |
|-----------------|-------------------------|
| Cómputo         | AWS Lambda (Java 21)    |
| API             | Amazon API Gateway REST |
| Base de Datos   | Amazon DynamoDB         |
| IaC / Deploy    | AWS SAM (template.yaml) |
| Build           | Apache Maven            |
