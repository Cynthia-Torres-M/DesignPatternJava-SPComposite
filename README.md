# Patrón de Diseño Composite — Ejemplo en Java (Maven)

Este proyecto demuestra el **Patrón de Diseño Composite**, un patrón estructural que permite tratar objetos individuales y composiciones de objetos de la misma manera.
En este ejemplo se modela una estructura jerárquica de *Componentes*, donde existen **Elementos simples** y **Contenedores** que pueden almacenar otros componentes.

## Objetivo del patrón

El patrón Composite permite:

* Representar jerarquías árbol.
* Tratar objetos simples y compuestos de manera uniforme.
* Añadir nuevos componentes sin modificar el código cliente.

## Estructura del ejemplo

```
src/
└── main/
    └── java/
        └── composite/
            ├── Component.java       # Interfaz común
            ├── Item.java            # Objeto hoja (Leaf)
            ├── Folder.java          # Objeto compuesto (Composite)
            └── Main.java            # Ejecución del ejemplo
```

## Descripción de las clases

### 1. Component (Interfaz)

Define las operaciones comunes para hojas y compuestos.

### 2. Item (Leaf)

Representa un elemento simple sin hijos.

### 3. Folder (Composite)

Representa un elemento que puede contener otros componentes.
Implementa métodos para agregar y mostrar hijos.

### 4. Main

Ejecuta el ejemplo creando una estructura completa y mostrándola en consola.

## Ejecución del programa

### Requisitos

* Java 8+
* Maven 3+

### Compilar el proyecto

```bash
mvn clean install
```

### Ejecutar

```bash
mvn exec:java -Dexec.mainClass="composite.Main"
```

## Ejemplo de salida en consola

```
Carpeta: Proyectos
  - Archivo: README.md
  Carpeta: Java
    - Archivo: Main.java
```

## Beneficios del patrón Composite

* Facilita trabajar con estructuras complejas.
* Evita condicionales al procesar hojas y compuestos.
* Alto nivel de extensibilidad.

## Licencia

Este proyecto es libre de uso para fines educativos.
