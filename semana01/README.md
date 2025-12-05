# Semana 1 - Veterinaria

## Objetivo
En esta semana se implementaron las clases básicas para la gestión de una veterinaria, aplicando conceptos de programación orientada a objetos (POO) como clases, atributos, métodos y relaciones simples.

## Clases Implementadas

### 1. Dueño
Representa al dueño de una mascota.

**Atributos:**
- `nombre` (String)
- `apellido` (String)
- `telefono` (String)
- `direccion` (String)

**Métodos:**
- Constructores
- Getters y Setters
- `toString()` para mostrar información del dueño

### 2. Mascota
Representa a la mascota de un dueño.

**Atributos:**
- `nombre` (String)
- `tipo` (String)
- `edad` (int)
- `dueno` (Dueño)

**Métodos:**
- Constructores
- Getters y Setters
- `toString()` para mostrar información de la mascota

### 3. Main
Clase principal para probar la creación de objetos `Dueño` y `Mascota` y mostrar su información.

```java
public class Main {
    public static void main(String[] args) {
        Dueño dueño1 = new Dueño("Juan", "Pérez", "123456789", "Calle Falsa 123");
        Mascota mascota1 = new Mascota("Firulais", "Perro", 3, dueño1);

        System.out.println(dueño1);
        System.out.println(mascota1);
    }
}
