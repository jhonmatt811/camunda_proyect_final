package com.example.workflow.model;

import javax.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "autenticacion_logs")
@Data
public class AutenticacionLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String usuario;

    @Column(name = "credenciales_validas")
    private boolean credencialesValidas;

    @Column(name = "fecha_intento")
    private LocalDateTime fechaIntento;
}