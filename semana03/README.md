# Mejoras - Semana 03

## Encapsulación Aplicada

### Clase: Mascota
- Atributos encapsulados: nombre, especie, edad, peso, vacunada
- Validaciones agregadas: nombres no vacíos, edad y peso positivos, especie válida

### Clase: Propietario
- Atributos encapsulados: nombre, telefono, email, direccion
- Validaciones: teléfono 10 dígitos, email contiene "@", nombre no vacío

### Clase: Cita
- Atributos encapsulados: mascota, propietario, fecha, motivo
- Validaciones: no aceptar valores nulos, motivo por defecto

## Constructores Sobrecargados

### Mascota
- Constructor completo: inicializa todos los atributos
- Constructor básico: inicializa solo nombre y especie

### Propietario
- Constructor completo: inicializa todos los atributos
- Constructor básico: inicializa nombre y teléfono

### Cita
- Constructor completo: inicializa mascota, propietario, fecha y motivo
- Constructor básico: inicializa mascota y propietario, valores por defecto para fecha y motivo

## Beneficios Logrados
- Mejor control de datos y seguridad en los objetos
- Evita estados inválidos
- Facilita mantenimiento y escalabilidad del código
