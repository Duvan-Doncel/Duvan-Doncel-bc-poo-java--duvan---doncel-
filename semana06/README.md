# Semana 06: Abstracción e Interfaces

## Dominio
Veterinaria

## Descripción
Sistema para gestionar mascotas, sus cuidados y actividades. 
Se implementa abstracción mediante clases abstractas, interfaces para comportamientos compartidos y polimorfismo para invocar métodos según la subclase concreta.

## Clases Abstractas Implementadas

### MascotaAbstract
- **Propósito:** Representa un concepto general de mascota con comportamiento común.
- **Métodos abstractos:**
  - `hacerSonido()`: Emite el sonido característico de la mascota.
- **Métodos concretos:**
  - `mostrarNombre()`: Imprime el nombre de la mascota.
- **Subclases:**
  - `Perro`
  - `Gato`

## Interfaces Implementadas

### Alimentable
- **Capacidad:** Permite definir métodos de alimentación para cualquier mascota.
- **Métodos:**
  - `comer()`: Indica que la mascota está comiendo.
  - `beber()`: Indica que la mascota está bebiendo.
- **Implementada por:**
  - `Perro`
  - `Gato`

### Entrenable
- **Capacidad:** Permite definir métodos de entrenamiento y juego.
- **Métodos:**
  - `entrenar()`: Realiza entrenamiento.
  - `jugar()`: Realiza juego o actividad lúdica.
- **Implementada por:**
  - `Perro`
  - `Gato`

## Jerarquía de Clases



## Principios SOLID Aplicados
1. **SRP:** Cada clase tiene una sola responsabilidad: MascotaAbstract define atributos y métodos generales, Perro y Gato implementan comportamiento específico.
2. **OCP:** Se pueden agregar nuevas subclases de MascotaAbstract sin modificar las existentes.
3. **LSP:** Perro y Gato pueden sustituir a MascotaAbstract en cualquier contexto.
4. **ISP:** Las interfaces Alimentable y Entrenable son específicas y no obligan a métodos innecesarios.
5. **DIP:** El Main interactúa con las clases mediante abstractas e interfaces, no con implementaciones concretas directamente.

## Compilación y Ejecución

```bash
# Compilar
javac semana-06/abstractas/*.java
javac semana-06/interfaces/*.java
javac semana-06/implementaciones/*.java
javac semana-06/Main.java

# Ejecutar
java semana06.Main


=== SISTEMA DE VETERINARIA ===

--- Sonidos de las mascotas ---
Nombre: Nala
Guau!

Nombre: Michi
Miau!

--- Alimentación ---
Perro comiendo
Perro bebiendo
Gato comiendo
Gato bebiendo

=== FIN DEL PROGRAMA ===
