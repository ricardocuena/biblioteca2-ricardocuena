
# Sistema de gestión de biblioteca

## Descripción

Este proyecto consiste en una aplicación Java para gestionar el funcionamiento de una biblioteca.

El programa está organizado en varias clases:

- **Biblioteca:** gestiona los libros, los socios y los préstamos. Permite prestar y devolver libros, buscar títulos y generar informes.
- **Libro:** representa los libros de la biblioteca y almacena información como el título, el autor, el ISBN, el año de publicación y su disponibilidad.
- **Socio:** representa a los usuarios de la biblioteca y gestiona sus datos y el límite de préstamos permitido según su edad.
- **DatosSocio:** agrupa los datos personales de cada socio, como el nombre, los apellidos, el DNI, el teléfono, el correo electrónico y la edad.
- **Prestamo:** representa un préstamo de un libro a un socio y permite calcular las multas por retraso.
- **Main:** contiene el método principal y ejecuta un ejemplo del funcionamiento de la aplicación.

## Requisitos

- Java 21 o superior.

## Compilar y ejecutar

Desde la carpeta raíz del proyecto, ejecutar:

```bash
javac -d out src/*.java
java -cp out Main
```

## Documentación

La documentación Javadoc de todas las clases está disponible en:

[Consultar la documentación](https://ricardocuena.github.io/biblioteca2-ricardocuena/)

## Estado de compilación

![Estado del workflow](https://github.com/ricardocuena/biblioteca2-ricardocuena/actions/workflows/compilar.yml/badge.svg)
