package com.example.workflow;

import com.example.workflow.model.Ticket;
import com.example.workflow.repository.TicketRepository;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component("cerrarCasoCRMDelegate")
@Slf4j
public class CerrarCasoCRMDelegate implements JavaDelegate {

    @Autowired
    private TicketRepository ticketRepository;

    @Override
    public void execute(DelegateExecution execution) {
        String ticketId = (String) execution.getVariable("ticketId");
        LocalDateTime ahora = LocalDateTime.now();

        // 1. Mantener actualizadas las variables del flujo de Camunda
        execution.setVariable("estadoCaso", "CERRADO");
        execution.setVariable("fechaCierre", ahora.toString());

        log.info("Procesando cierre formal de caso en CRM para el Ticket: {}", ticketId);

        // 2. Persistencia y actualización en H2
        ticketRepository.findByTicketUuid(ticketId).ifPresentOrElse(
                ticket -> {
                    ticket.setEstado("CERRADO");
                    ticket.setFechaCierre(ahora);
                    ticket.setResolucion("Caso resuelto exitosamente por el canal asignado.");

                    ticketRepository.save(ticket); // Hace el UPDATE en la tabla tickets
                    log.info("Base de datos H2 actualizada: Ticket {} marcado como CERRADO.", ticketId);
                },
                () -> {
                    log.error("Error Crítico: No se encontró el Ticket {} en la base de datos al intentar cerrar.", ticketId);
                }
        );
    }
}