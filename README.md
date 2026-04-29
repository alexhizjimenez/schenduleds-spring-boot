# Spring Boot Scheduled Tasks 🕒

Este repositorio contiene la implementación y configuración de tareas programadas utilizando la anotación `@Scheduled` de Spring Boot.

## ⚙️ Configuración

### 1. Habilitar el Programador
Para que Spring reconozca las tareas programadas, es necesario agregar la anotación `@EnableScheduling` en la clase principal o en una clase de configuración:

```java
@SpringBootApplication
@EnableScheduling
public class App {
    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }
}


## 🛠️ Tipos de Programación

A continuación, se detallan los tipos de configuración que utilizaremos en el proyecto:

### 1. Fixed Rate (Tasa Fija)
Se utiliza cuando queremos que la tarea inicie en intervalos exactos, sin importar cuánto dure la ejecución anterior.
* **Uso:** `@Scheduled(fixedRate = 5000)`
* **Ideal para:** Sincronizaciones constantes de datos ligeros.

### 2. Fixed Delay (Retraso Fijo)
La tarea espera un tiempo específico **después** de que la ejecución anterior haya finalizado.
* **Uso:** `@Scheduled(fixedDelay = 5000)`
* **Ideal para:** Procesos pesados donde no queremos que se solapen las ejecuciones.

### 3. Initial Delay (Retraso Inicial)
Se combina con los anteriores para evitar que la tarea se ejecute inmediatamente al arrancar la aplicación.
* **Uso:** `@Scheduled(initialDelay = 10000, fixedRate = 5000)`

### 4. Cron Expressions (Expresiones Cron)
Para una precisión total basada en el calendario (hora, día del mes, día de la semana).
* **Uso:** `@Scheduled(cron = "0 15 10 * * ?")` -> (10:15 AM todos los días).

---

## 💻 Implementación de Referencia

```java
@Component
public class TaskService {

    /**
     * Tipo: Fixed Rate
     * Ejecuta cada 1 minuto (60,000 ms)
     */
    @Scheduled(fixedRate = 60000)
    public void trackMetrics() {
        // Lógica de monitoreo
    }

    /**
     * Tipo: Cron Expression
     * Ejecuta a las 2:00 AM de lunes a viernes
     */
    @Scheduled(cron = "0 0 2 * * MON-FRI")
    public void runBackup() {
        // Lógica de respaldo de base de datos
    }
}