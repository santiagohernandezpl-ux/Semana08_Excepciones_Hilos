# Proyecto de Cuenta Bancaria con Hilos

Este proyecto demuestra el uso de hilos y sincronización en Java para simular operaciones bancarias concurrentes.

## Sincronización en Java: synchronized vs no synchronized

### Sin sincronización (sin synchronized)

Cuando los métodos no están sincronizados, pueden ocurrir condiciones de carrera, lo que significa que múltiples hilos pueden acceder y modificar los datos simultáneamente. Esto puede resultar en:

- Lecturas sucias (dirty reads)
- Actualizaciones perdidas
- Resultados inconsistentes

Ejemplo de salida sin sincronización:
```
Saldo inicial: 1000.0
Cajero-1 intenta retirar: 300.0
Cajero-2 intenta retirar: 500.0
Cajero-3 intenta retirar: 400.0
Cajero-1 realizó un retiro de: 300.0
Cajero-1 - Saldo restante: 700.0
Cajero-2 realizó un retiro de: 500.0
Cajero-2 - Saldo restante: 200.0
Cajero-3 realizó un retiro de: 400.0
Cajero-3 - Saldo restante: -200.0  // ¡Resultado incorrecto!
```

### Con sincronización (usando synchronized)

Cuando los métodos están sincronizados:

- Solo un hilo puede ejecutar un método sincronizado a la vez
- Se garantiza la consistencia de los datos
- Las operaciones son atómicas
- Se evitan las condiciones de carrera

Ejemplo de salida con sincronización:
```
Saldo inicial: 1000.0
Cajero-1 intenta retirar: 300.0
Cajero-1 realizó un retiro de: 300.0
Cajero-1 - Saldo restante: 700.0
Cajero-2 intenta retirar: 500.0
Cajero-2 realizó un retiro de: 500.0
Cajero-2 - Saldo restante: 200.0
Cajero-3 intenta retirar: 400.0
Cajero-3: Saldo insuficiente para realizar el retiro
Saldo final: 200.0  // ¡Resultado correcto!
```

## Beneficios de la sincronización en este proyecto

1. Garantiza que el saldo de la cuenta siempre sea consistente
2. Previene retiros que excedan el saldo disponible
3. Asegura que las operaciones bancarias sean seguras y confiables
4. Mantiene la integridad de los datos en un entorno multihilo

## Cómo ejecutar el proyecto

1. Asegúrate de tener Java 17 instalado
2. Clona el repositorio
3. Ejecuta el proyecto usando Maven:
   ```
   mvn clean install
   mvn exec:java -Dexec.mainClass="org.example.Main"
   ```
