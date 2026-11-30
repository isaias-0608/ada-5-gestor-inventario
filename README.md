# Actividad de Aprendizaje 5: Gestor de inventario

Proyecto individual de Construcción de Software para corregir y documentar el módulo heredado `GestorInventario`.

## Cambios realizados

- Se valida que el precio sea finito y no negativo, y que el descuento esté entre 0 y 100 por ciento.
- Se aplica el descuento de cliente frecuente del 5 por ciento después del descuento principal.
- Se considera suficiente un stock igual a la cantidad solicitada; conteos inválidos se rechazan.
- Se impide generar códigos con números de lote no positivos. La categoría se recorta y normaliza con una configuración regional independiente.
- Se añadieron 16 pruebas JUnit 5 para casos normales, límites y entradas inválidas, sin condicionales ni ciclos en los métodos de prueba.
- Se documentaron la clase y sus métodos públicos con Javadoc.

## Requisitos

- JDK 11 o posterior
- Apache Maven 3.8 o posterior

## Ejecutar las pruebas

```sh
mvn test
```

## Regenerar Javadoc

```sh
javadoc -d docs -encoding UTF-8 -charset UTF-8 -author -version src/main/java/GestorInventario.java
```

La documentación generada se encuentra en `docs/index.html`.
