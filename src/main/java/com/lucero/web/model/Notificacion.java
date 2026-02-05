package com.lucero.web.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notificaciones")
public class Notificacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String destino;
    
    @Column(columnDefinition = "TEXT")
    private String mensaje;
    
    private String link;
    
    private LocalDateTime fechaEnvio;

    @PrePersist
    public void prePersist() { 
        this.fechaEnvio = LocalDateTime.now(); 
    }

    // Getters y Setters (Importante para que JPA funcione)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }
}