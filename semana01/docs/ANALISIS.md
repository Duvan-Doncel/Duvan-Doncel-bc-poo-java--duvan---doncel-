# Análisis del Dominio: Clínica Veterinaria "Cuidado Animal"

## 1. Identificación de Objetos

### Objeto Principal: Mascota
- **Justificación:** Representa los animales atendidos en la clínica.
- **Atributos identificados:**
  - nombre: String - nombre de la mascota
  - tipo: String - especie de la mascota
  - edad: int - edad de la mascota en años
  - peso: double - peso de la mascota en kg
  - vacunada: boolean - indica si la mascota está vacunada
- **Comportamientos:**
  - mostrarInformacion(): muestra los datos de la mascota
  - calcularDosisVacuna(): devuelve la dosis de vacuna según peso
  - getNombre(): devuelve el nombre
  - setVacunada(): cambia el estado de vacunación

### Objeto Secundario: Propietario
- **Justificación:** Representa la persona dueña de la mascota.
- **Atributos identificados:**
  - nombre: String - nombre del propietario
  - telefono: String - número de contacto
  - direccion: String - dirección del propietario
  - mascotasRegistradas: int - cantidad de mascotas registradas
- **Relación con objeto principal:** Un propietario puede tener una o varias mascotas.

## 2. Diagrama de Clases (Texto)
Mascota <>--- Propietario

## 3. Decisiones de Diseño
- Atributos esenciales para identificar y gestionar mascotas y propietarios
- Métodos que permiten mostrar información y calcular dosis
- Se identificó relación de asociación entre Mascota y Propietario

## 4. Dificultades Encontradas
- Ninguna relevante
