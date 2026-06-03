# Plan de Tareas — POS Serverless (SDD)

## Fase 1: Especificación (Spec-Driven Development)

- [x] **TASK-01**: Definir requisitos funcionales RF-01 y RF-02 en `requirements.md`
- [x] **TASK-02**: Diseñar contratos de API y estructura de tablas DynamoDB en `design.md`
- [x] **TASK-03**: Crear plantilla SAM (`template.yaml`) con recursos de infraestructura

## Fase 2: Implementación del Backend Serverless

- [x] **TASK-04**: Implementar `ObtenerProductosHandler` — Lambda para GET /productos
- [x] **TASK-05**: Implementar `CrearVentaHandler` — Lambda para POST /ventas
- [x] **TASK-06**: Implementar validación de entrada en `CrearVentaHandler` (HTTP 400)
- [x] **TASK-07**: Configurar `DynamoDbConfig` para cliente local y producción

## Fase 3: Pruebas

- [x] **TASK-08**: Escribir pruebas unitarias para `ObtenerProductosHandler`
- [x] **TASK-09**: Escribir pruebas unitarias para `CrearVentaHandler`
- [x] **TASK-10**: Escribir pruebas unitarias para `VentaValidator`

## Fase 4: Despliegue

- [ ] **TASK-11**: Ejecutar `sam build` para compilar el proyecto
- [ ] **TASK-12**: Ejecutar `sam local start-api` para pruebas locales
- [ ] **TASK-13**: Ejecutar `sam deploy --guided` para despliegue en AWS
