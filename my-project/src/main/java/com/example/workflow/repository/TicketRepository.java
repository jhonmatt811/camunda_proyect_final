package com.example.workflow.repository;


import com.example.workflow.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    // Método clave para recuperar el ticket usando el UUID del flujo
    Optional<Ticket> findByTicketUuid(String ticketUuid);
}