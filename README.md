# Benchmarking de Estrategias de Programación Multihilo con Spring Boot

Hecho por Mario Llansó, Sergio Martín y Miguel de Dios 

Esta es una aplicación hecha en Spring Boot (Java 17) que permite comparar el rendimiento de distintas formas de ejecutar tareas en paralelo (multihilo).

## Propósito:
El proyecto busca medir y comparar el rendimiento de varias estrategias de ejecución concurrente en Java.
Usamos Spring Boot para hacer pruebas automáticas (benchmarks) y ver cómo cambian los tiempos de ejecución según el número de tareas e hilos.

## Requisitos
- Java 17+
- Maven 3.9+

## Cómo compilar

```bash
mvn -q -DskipTests package
```

## Ejecutar (modo CLI, sin servidor web)

```bash

mvn -q -DskipTests package

# Listar modos disponibles
java -jar target/concurrency-benchmark-0.0.1-SNAPSHOT.jar modes

# Ejecutar benchmark con configuración personalizada  
java -jar target/concurrency-benchmark-0.0.1-SNAPSHOT.jar start --tasks 80 --threads 8 --taskType PRIMES --executorType FIXED

# Ver último resultado
java -jar target/concurrency-benchmark-0.0.1-SNAPSHOT.jar result
```

## Comandos disponibles

- ``modes`` → Muestra los modos disponibles (JSON en consola).

- ``start`` --tasks N --threads M --taskType PRIMES|MATRIX|HASH [--executorType FIXED|CACHED] → Lanza las pruebas con los parámetros indicados.

- ``result`` → Muestra el resultado del último benchmark (en memoria).

## Estructura del proyecto

Paquete raíz: `com.concurrentbenchmark`.

- `controller` – REST controllers
- `service` – interfaces e implementación mínima
- `domain` – enums de modos y tipos de tarea
- `tasks` – interfaces y stubs de tareas
- `dto` – objetos de transporte
- `model` – POJOs internos
- `config` – configuración asíncrona y ejecutores (skeleton)
- `util` – utilidades (Stopwatch, MathUtil)

## Notas
- Lógica compleja no implementada aún; los endpoints devuelven datos simulados.
- Es posible ajustar los tamaños de los thread pools en ``application.yml`` cambiando los parámetros ``size`` y ``max-size``.
- Los resultados del benchmark se devuelven en formato JSON con información de tiempo, aceleración y eficiencia