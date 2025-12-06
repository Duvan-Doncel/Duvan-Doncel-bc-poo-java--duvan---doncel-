# Jerarquía de Clases - Semana 04

## Diagrama
     Persona
     /    \
Dueño   Veterinario

## Justificación
Elegí esta jerarquía porque tanto los dueños como los veterinarios comparten atributos básicos como nombre, teléfono y dirección. La herencia permite reutilizar estos atributos y métodos comunes.

## Atributos Heredados
- nombre (String)
- telefono (String)
- direccion (String)

## Métodos Sobrescritos
- mostrarInfo(): imprime información adicional específica de cada subclase
- saludar(): permite polimorfismo
