package com.example.workflow;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("analisisBIDelegate")
public class AnalisisBIDelegate implements JavaDelegate{
    @Override
    public void execute(DelegateExecution execution) {

        Long calificacion = (Long) execution.getVariable("calificacion");
        String comentario = (String) execution.getVariable("comentario");

        System.out.println("Ejecutando análisis BI e IA...");
        System.out.println("Calificación CSAT: " + calificacion);
        System.out.println("Comentario: " + comentario);

        String riesgo = "BAJO";

        if (calificacion != null && calificacion <= 2) {
            riesgo = "ALTO";
        }

        execution.setVariable("nivelRiesgo", riesgo);

        System.out.println("Nivel de riesgo detectado: " + riesgo);
    }
}
