package com.itsqmet.service;

import com.itsqmet.entity.Citas;
import com.itsqmet.entity.Servicio;
import com.itsqmet.repository.*;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CitasServicio {

    @Autowired
    private citasRepositorio citasRepositorio;

    @Autowired
    private clienteRepositorio clienteRepositorio;

    @Autowired
    private servicioRepositorio servicioRepositorio;

    @Autowired
    private profesionalRepositorio profesionalRepositorio;

    @Autowired
    private negocioRepositorio negocioRepositorio;

    @Transactional
    public Citas agendarNuevaCita(Citas nuevaCita) throws Exception {
        clienteRepositorio.findById(nuevaCita.getClienteId())
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));

        profesionalRepositorio.findById(nuevaCita.getProfesionalId())
                .orElseThrow(() -> new IllegalArgumentException("Profesional no encontrado"));

        if (nuevaCita.getServicioId() != null) {
            Servicio servicio = servicioRepositorio.findById(nuevaCita.getServicioId())
                    .orElseThrow(() -> new IllegalArgumentException("Servicio no encontrado"));
            nuevaCita.setDuracionServicioHoras(servicio.getDuracionHoras());
        }

        if (nuevaCita.getNegocioId() != null) {
            negocioRepositorio.findById(nuevaCita.getNegocioId())
                    .orElseThrow(() -> new IllegalArgumentException("Negocio no encontrado"));
        }

        if (nuevaCita.getFechaHoraInicio() == null)
            throw new IllegalArgumentException("Fecha y hora de inicio obligatoria");

        if (nuevaCita.getDuracionServicioHoras() == null || nuevaCita.getDuracionServicioHoras() <= 0)
            throw new IllegalArgumentException("Duración del servicio obligatoria");

        nuevaCita.setFechaHoraFin(nuevaCita.getFechaHoraInicio().plusHours(nuevaCita.getDuracionServicioHoras()));

        List<Citas> conflictivas = citasRepositorio.findConflictingAppointments(
                nuevaCita.getProfesionalId(), nuevaCita.getFechaHoraInicio(), nuevaCita.getFechaHoraFin()
        );

        if (!conflictivas.isEmpty())
            throw new IllegalArgumentException("Conflicto de horario con otra cita");

        if (nuevaCita.getEstadoCita() == null)
            nuevaCita.setEstadoCita(Citas.EstadoCita.PENDIENTE);

        return citasRepositorio.save(nuevaCita);
    }

    public List<Citas> obtenerCitasPorCliente(ObjectId clienteId) {
        return citasRepositorio.findByClienteIdOrderByFechaHoraInicioAsc(clienteId);
    }

    public List<Citas> obtenerCitasPorProfesional(ObjectId profesionalId) {
        return citasRepositorio.findByProfesionalIdOrderByFechaHoraInicioAsc(profesionalId);
    }

    public List<Citas> obtenerCitasPorNegocio(ObjectId negocioId) {
        return citasRepositorio.findByNegocioIdOrderByFechaHoraInicioAsc(negocioId);
    }

    @Transactional
    public Citas actualizarCita(ObjectId id, Citas citaActualizada) throws Exception {
        Citas existente = citasRepositorio.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cita no encontrada"));

        if (citaActualizada.getFechaHoraInicio() != null)
            existente.setFechaHoraInicio(citaActualizada.getFechaHoraInicio());
        if (citaActualizada.getDuracionServicioHoras() != null)
            existente.setDuracionServicioHoras(citaActualizada.getDuracionServicioHoras());
        if (citaActualizada.getEstadoCita() != null)
            existente.setEstadoCita(citaActualizada.getEstadoCita());

        if (existente.getFechaHoraInicio() != null && existente.getDuracionServicioHoras() != null)
            existente.setFechaHoraFin(existente.getFechaHoraInicio().plusHours(existente.getDuracionServicioHoras()));

        return citasRepositorio.save(existente);
    }

    public void eliminarCita(ObjectId id) {
        if (!citasRepositorio.existsById(id))
            throw new IllegalArgumentException("Cita no encontrada");
        citasRepositorio.deleteById(id);
    }

    public Optional<Citas> buscarCitaPorId(ObjectId id) {
        return citasRepositorio.findById(id);
    }

    public List<Citas> obtenerTodasLasCitas() {
        return citasRepositorio.findAll();
    }
}
