package com.example.workflow;

import com.example.workflow.model.Ticket;
import com.example.workflow.repository.TicketRepository;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.UUID;

@Component("generateTicket")
@Slf4j
public class GenerateTicketDelegate implements JavaDelegate {

    @Autowired
    private TicketRepository ticketRepository; // Inyección de BD

    @Override
    public void execute(DelegateExecution execution) {
        String ticketId = "TK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        execution.setVariable("ticketId", ticketId);
        execution.setVariable("fechaCreacion", LocalDateTime.now().toString());

        // --- PERSISTENCIA EN H2 ---
        Ticket nuevoTicket = new Ticket();
        nuevoTicket.setTicketUuid(ticketId);
        nuevoTicket.setEstado("Abierto");
        nuevoTicket.setFechaCreacion(LocalDateTime.now());

        ticketRepository.save(nuevoTicket); // Guarda en la tabla tickets

        log.info("Ticket generado y guardado en H2 con éxito: {}", ticketId);
    }
}