# Sistema POS Serverless — AWS SAM

Aplicación de Punto de Venta (POS) construida con arquitectura **Serverless** sobre AWS, siguiendo la metodología **Spec-Driven Development (SDD)**.

## 🏗️ Arquitectura

```
Cliente (Frontend)
       │
       ▼
 API Gateway (REST)
  ├── GET  /productos  ──▶  Lambda: ObtenerProductosFunction  ──▶  DynamoDB: pos-productos
  └── POST /ventas     ──▶  Lambda: CrearVentaFunction        ──▶  DynamoDB: pos-ventas
```

## 📋 Especificaciones (SDD)

| Archivo | Descripción |
|---|---|
| `.kiro/specs/requirements.md` | Requisitos funcionales y criterios de aceptación |
| `.kiro/specs/design.md` | Diseño arquitectónico y contratos de API |
| `.kiro/specs/tasks.md` | Plan de tareas de implementación |

## 🚀 Endpoints

| Método | Ruta | Descripción |
|--------|------|-------------|
| `GET`  | `/productos` | Lista todos los productos del inventario |
| `POST` | `/ventas`    | Registra una nueva venta |

## 🗂️ Estructura del Proyecto

```
├── template.yaml              # Infraestructura como código (AWS SAM)
├── .kiro/specs/               # Especificaciones SDD
│   ├── requirements.md
│   ├── design.md
│   └── tasks.md
├── pos-backend/               # Código fuente Lambda (Java + Maven)
│   ├── pom.xml
│   └── src/
│       └── main/java/com/pos/
│           ├── handlers/
│           │   ├── ObtenerProductosHandler.java
│           │   └── CrearVentaHandler.java
│           ├── config/
│           │   └── DynamoDbConfig.java
│           ├── repository/
│           │   ├── ProductoRepository.java
│           │   └── VentaRepository.java
│           └── validator/
│               └── VentaValidator.java
└── pos-frontend/              # Interfaz de usuario (React/Next.js)
```

## 🛠️ Requisitos Previos

- [AWS SAM CLI](https://docs.aws.amazon.com/serverless-application-model/latest/developerguide/install-sam-cli.html)
- Java 21
- Maven 3.9+
- Docker (para pruebas locales con SAM)

## ▶️ Ejecución Local

```bash
# 1. Compilar el proyecto
sam build

# 2. Iniciar API localmente (requiere Docker)
sam local start-api

# 3. Probar endpoints
curl http://localhost:3000/productos
curl -X POST http://localhost:3000/ventas \
  -H "Content-Type: application/json" \
  -d '{"productos":[{"id":"PROD-001","nombre":"Café","cantidad":1,"precio":3.50}],"total":3.50,"terminalId":"T-01"}'
```

## ☁️ Despliegue en AWS

```bash
sam deploy --guided
```

## 🧪 Pruebas Unitarias

```bash
cd pos-backend
mvn test
```
