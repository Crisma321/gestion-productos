# Módulo de gestión de productos (JDBC)

Evidencia GA7-220501096-AA2-EV01 - Codificación de módulos del software.
Aprendiz: Cristopher Matheo Tamayo Muñoz - Ficha 3336081 - Análisis y Desarrollo de Software.

## Requisitos
- JDK 17 o superior
- MySQL 8
- Maven (o importar el proyecto en NetBeans/IntelliJ)

## Ejecución
1. Ejecutar `sql/inventario.sql` en MySQL.
2. Ajustar usuario y clave en `src/main/resources/db.properties`.
3. Ejecutar la clase `co.edu.sena.proyecto.vista.Principal`.

## Funcionalidades
Inserción, consulta (todos y por id), actualización y eliminación de productos mediante JDBC y `PreparedStatement`.

## Estándares aplicados
Paquetes en minúsculas, clases en PascalCase, métodos y variables en camelCase, constantes en MAYÚSCULAS, Javadoc en métodos públicos y `try-with-resources` para cerrar recursos.
