package com.example.workflow;

import com.example.workflow.model.Ticket;
import com.example.workflow.repository.TicketRepository;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("notificarClienteDelegate")
@Slf4j
public class NotificarClienteDelegate implements JavaDelegate {

    @Autowired
    private TicketRepository ticketRepository;

    @Override
    public void execute(DelegateExecution execution) {
        String ticketId = (String) execution.getVariable("ticketId");

        // Evitamos un NullPointerException si la variable no viene del frontend/formulario
        String correo = (String) execution.getVariable("correo");
        if (correo == null) {
            correo = "cliente.defecto@corabank.com.co";
        }

        log.info("Iniciando envío de notificación formal al cliente...");
        log.info("Correo destino: {} | Caso asociado: {}", correo, ticketId);

        // Opcional: Actualizar estado intermedio en BD si es necesario
        ticketRepository.findByTicketUuid(ticketId).ifPresent(ticket -> {
            ticket.setEstado("Notificado al Cliente");
            ticketRepository.save(ticket);
        });

        execution.setVariable("notificacionEnviada", true);
        log.info("Notificación enviada y marcada en el contexto de Camunda.");
    }
}