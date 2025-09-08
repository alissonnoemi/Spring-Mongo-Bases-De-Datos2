package com.itsqmet.entity;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Document(collection = "citas")
public class Citas {
    @Id
    private ObjectId id;

    @NotNull
    private LocalDateTime fechaHoraInicio;

    @NotNull
    private LocalDateTime fechaHoraFin;

    private Long duracionServicioHoras;

    private EstadoCita estadoCita;

    private ObjectId clienteId;
    private ObjectId servicioId;
    private ObjectId profesionalId;
    private ObjectId negocioId;

    private String observaciones;
    private boolean notificado;

    public enum EstadoCita { PENDIENTE, CONFIRMADA, COMPLETADA, CANCELADA, REPROGRAMADA }

    // Getters y Setters
    public ObjectId getId() { return id; }
    public void setId(ObjectId id) { this.id = id; }

    public LocalDateTime getFechaHoraInicio() { return fechaHoraInicio; }
    public void setFechaHoraInicio(LocalDateTime fechaHoraInicio) { this.fechaHoraInicio = fechaHoraInicio; }

    public LocalDateTime getFechaHoraFin() { return fechaHoraFin; }
    public void setFechaHoraFin(LocalDateTime fechaHoraFin) { this.fechaHoraFin = fechaHoraFin; }

    public Long getDuracionServicioHoras() { return duracionServicioHoras; }
    public void setDuracionServicioHoras(Long duracionServicioHoras) { this.duracionServicioHoras = duracionServicioHoras; }

    public EstadoCita getEstadoCita() { return estadoCita; }
    public void setEstadoCita(EstadoCita estadoCita) { this.estadoCita = estadoCita; }

    public ObjectId getClienteId() { return clienteId; }
    public void setClienteId(ObjectId clienteId) { this.clienteId = clienteId; }

    public ObjectId getServicioId() { return servicioId; }
    public void setServicioId(ObjectId servicioId) { this.servicioId = servicioId; }

    public ObjectId getProfesionalId() { return profesionalId; }
    public void setProfesionalId(ObjectId profesionalId) { this.profesionalId = profesionalId; }

    public ObjectId getNegocioId() { return negocioId; }
    public void setNegocioId(ObjectId negocioId) { this.negocioId = negocioId; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public boolean isNotificado() { return notificado; }
    public void setNotificado(boolean notificado) { this.notificado = notificado; }
}
