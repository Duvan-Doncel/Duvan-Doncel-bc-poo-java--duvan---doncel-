# Análisis de Polimorfismo - Clínica Veterinaria

## 1. Sobrecarga (Overloading)

### Métodos Sobrecargados
- `calcularDosis(double factor)` → Calcula la dosis básica de medicamento según el peso de la mascota.
- `calcularDosis(double factor, double extra)` → Calcula la dosis con un extra adicional de medicamento.
- `buscarMascota(String nombre)` → Busca una mascota específica por nombre.
- `buscarMascotaPorTipo(String tipo)` → Busca todas las mascotas de un tipo específico (Perro, Gato, etc.).

### Justificación
La sobrecarga tiene sentido porque:
- Podemos calcular dosis de diferentes maneras sin crear métodos con nombres distintos.
- Permite búsquedas flexibles de mascotas según distintos criterios, manteniendo el código organizado.

---

## 2. Sobrescritura (Overriding)

### Tabla Comparativa

| Método          | Clase Padre | Perro                                           | Gato                                         |
|-----------------|------------|------------------------------------------------|---------------------------------------------|
| mostrarInfo()   | Mascota    | Muestra información del perro incluyendo si está entrenado | Muestra información del gato incluyendo si está castrado |
| calcularDosis() | Mascota    | Ajusta dosis si está entrenado (reducción 10%) | Ajusta dosis si está castrado (reducción 5%) |

### Ejemplo de Código

```java
Perro p1 = new Perro("Firulais", 3, 12.5, true);
Gato g1 = new Gato("Michi", 2, 5.0, false);

p1.mostrarInfo();  // Ejecuta la versión de Perro
g1.mostrarInfo();  // Ejecuta la versión de Gato

double dosisPerro = p1.calcularDosis(2.0);
double dosisGato = g1.calcularDosis(1.5);

