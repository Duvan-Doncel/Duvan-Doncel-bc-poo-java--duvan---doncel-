
---

## Descripción de Clases

- **Mascota.java**
  - Clase padre que contiene atributos comunes (`nombre`, `edad`, `peso`, `vacunado`)
  - Métodos `mostrarInfo()` y `calcularDosis(double)` que serán sobrescritos en subclases.

- **Perro.java** y **Gato.java**
  - Subclases de `Mascota`
  - Sobrescriben `mostrarInfo()` y `calcularDosis(double)` para comportamientos específicos de cada tipo de mascota.

- **ClinicaVeterinaria.java**
  - Contiene métodos polimórficos que aceptan `Mascota` como parámetro.
  - Implementa sobrecarga para:
    - `calcularDosis(double)`
    - `calcularDosis(double, double)`
    - `buscarMascota(String)`
    - `buscarMascotaPorTipo(String)`

- **Main.java**
  - Demostración completa de:
    - Sobrecarga
    - Sobrescritura
    - Polimorfismo dinámico usando ArrayList de `Mascota`

---

## Funcionalidades Implementadas

1. **Sobrecarga (Overloading)**
   - Calcular dosis básica o con ajustes.
   - Buscar mascotas por nombre o por tipo.

2. **Sobrescritura (Overriding)**
   - Métodos específicos en `Perro` y `Gato` usando `@Override`.
   - Ej: `mostrarInfo()` y `calcularDosis(double)` adaptados según la subclase.

3. **Polimorfismo Dinámico**
   - Se usan referencias de `Mascota` para manejar objetos de diferentes subclases.
   - Ejemplo: un `ArrayList<Mascota>` que contiene `Perro` y `Gato` y llama a métodos sobrescritos automáticamente.

---

## Ejemplo de Ejecución

