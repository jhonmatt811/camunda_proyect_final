package com.example.workflow.model;

import javax.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "tickets")
@Data
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ticket")
    private Long id;

    @Column(name = "ticket_uuid", unique = true, nullable = false)
    private String ticketUuid;

    private String estado;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    // NUEVOS CAMPOS PARA EL CIERRE
    @Column(name = "fecha_cierre")
    private LocalDateTime fechaCierre;

    private String resolucion;
}