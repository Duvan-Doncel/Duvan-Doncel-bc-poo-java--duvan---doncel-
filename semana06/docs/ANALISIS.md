# Análisis de Diseño - Semana 06: Veterinaria

## 1. Identificación de Abstracciones

### Clase Abstracta: MascotaAbstract
**¿Por qué es abstracta?**
- Representa un concepto general de mascota con atributos y métodos comunes.
- Comportamiento común: nombre, edad, mostrar información.
- Comportamiento variable: sonido característico (hacerSonido).

**Jerarquía:**



## 2. Interfaces Implementadas

### Alimentable
**Capacidad que define:** Métodos relacionados con la alimentación de las mascotas.  

**Clases que la implementan:**
- `Perro`: Necesita comer y beber, comportamiento específico.
- `Gato`: Necesita comer y beber, comportamiento específico.

### Entrenable
**Capacidad que define:** Métodos relacionados con entrenamiento y juego.  

**Clases que la implementan:**
- `Perro`: Participa en entrenamientos y juegos.
- `Gato`: Participa en juegos y actividades lúdicas.

## 3. Decisiones de Diseño

### ¿Por qué Clase Abstracta vs Interface?
**Elegí clase abstracta para MascotaAbstract porque:**
- Existe una relación "es-un" clara.
- Comparte atributos y métodos concretos reutilizables.
- Permite definir métodos abstractos para que las subclases los implementen.

**Elegí interfaces para Alimentable y Entrenable porque:**
- Representan capacidades independientes de la jerarquía.
- Permiten múltiples implementaciones sin limitar la herencia.
- Solo definen contratos de métodos.

## 4. Principios SOLID Aplicados

### Single Responsibility Principle (SRP)
- Cada clase tiene una única responsabilidad: MascotaAbstract define la estructura, Perro y Gato implementan comportamiento específico, interfaces definen capacidades.

### Open/Closed Principle (OCP)
- El sistema puede extenderse agregando nuevas subclases de MascotaAbstract o nuevas interfaces sin modificar clases existentes.

### Liskov Substitution Principle (LSP)
- Las subclases Perro y Gato pueden sustituir a MascotaAbstract en cualquier contexto que use la clase abstracta.

### Interface Segregation Principle (ISP)
- Interfaces específicas: Alimentable y Entrenable no obligan a implementar métodos innecesarios en otras clases.

### Dependency Inversion Principle (DIP)
- Main interactúa con referencias de tipo abstracta e interfaces, no directamente con clases concretas, manteniendo bajo acoplamiento.

## 5. Mejoras Logradas

**Antes (Semana 05):**
- Clase Mascota concreta con métodos redundantes.
- No existían interfaces para capacidades compartidas.
- Polimorfismo limitado solo a sobrecarga/sobrescritura.

**Después (Semana 06):**
- MascotaAbstract como clase base con métodos abstractos y concretos.
- Interfaces Alimentable y Entrenable aplicadas.
- Polimorfismo con lista de tipo abstracto y referencias a interfaces.
- Diseño más limpio, extensible y con cumplimiento de SOLID.

## 6. Diagrama de Clases





## 7. Desafíos y Soluciones

**Desafío 1:** Implementar polimorfismo usando clase abstracta y listas.  
**Solución:** Crear array de MascotaAbstract y almacenar Perro y Gato.

**Desafío 2:** Implementar múltiples interfaces en la misma clase.  
**Solución:** Hacer que Perro y Gato implementen Alimentable y Entrenable, usando @Override en todos los métodos.

## 8. Próximos Pasos
- Agregar nuevas subclases de mascotas (Ave, Conejo, Reptil).  
- Implementar interfaz para servicios veterinarios (Consultable, Vacunable).  
- Ampliar Main para simular historial médico y citas.
