package com.alexhiz.schenduleds.services;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
@Service
public class SchenduledService {

    @Scheduled(fixedRate = 5000) // Ejecuta cada 5 segundos
    public void executeTask() {
        System.out.println("Ejecuando tarea programada cada 5 segundos.");
    }

    @Scheduled(fixedDelay = 5000) // Ejecuta 5 segundos después de que la tarea anterior haya terminado
    public void executeTaskWithDelay() {
        System.out.println("Ejecuando tarea programada con retraso.");
    }

    @Scheduled(initialDelay = 10000, fixedRate = 5000) // Ejecuta cada 5 segundos después de un retraso inicial de 10 segundos
    public void executeTaskWithInitialDelay() {
        System.out.println("Ejecuando tarea programada con retraso inicial.");
    }

    // Ejemplo de tarea programada utilizando una expresión cron para ejecutar cada minuto
    //CRON: segundos, minutos, horas, día del mes, mes, día de la semana
    // La expresión cron "0 0/1 * * * ?" significa: "En el segundo 0, cada minuto, cada hora, cada día del mes, cada mes, cualquier día de la semana"
    @Scheduled(cron = "0 0/1 * * * ?") // Ejecuta cada minuto
    public void executeTaskManually() {
        System.out.println("Ejecuando tarea programada manualmente.");
    }

    @Scheduled(cron = "0 15 10 * * ?") // Ejecuta a las 10:15 AM todos los días
    public void executeTaskManuallyTenFifteen() {
        System.out.println("Ejecuando tarea programada manualmente. 10:15 AM todos los días");
    }

    @Scheduled(cron = "0 0 2 * * MON-FRI")
    public void executeTaskManuallyTwoAMWeekdays() {
        System.out.println("Ejecuando tarea programada manualmente. 2:00 AM de lunes a viernes");
    }



}
