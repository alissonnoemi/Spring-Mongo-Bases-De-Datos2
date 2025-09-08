package com.itsqmet.service;

import com.itsqmet.entity.Negocio;
import com.itsqmet.entity.Profesional;
import com.itsqmet.repository.negocioRepositorio;
import com.itsqmet.repository.profesionalRepositorio;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProfesionalServicio {

    @Autowired
    private profesionalRepositorio profesionalRepositorio;

    @Autowired
    private negocioRepositorio negocioRepositorio;

    public List<Profesional> obtenerTodosLosProfesionales() {
        return profesionalRepositorio.findAll();
    }

    public Optional<Profesional> obtenerProfesionalPorId(String id) {
        return profesionalRepositorio.findById(new ObjectId(id));
    }

    @Transactional
    public Profesional guardarProfesional(Profesional profesional) {
        if (profesional.getNegocioId() == null) {
            throw new IllegalArgumentException("Negocio asociado obligatorio");
        }
        return profesionalRepositorio.save(profesional);
    }

    @Transactional
    public Profesional editarProfesional(String id, Profesional profesionalActualizado) {
        Profesional existente = profesionalRepositorio.findById(new ObjectId(id))
                .orElseThrow(() -> new IllegalArgumentException("Profesional no encontrado"));

        existente.setNombreCompleto(profesionalActualizado.getNombreCompleto());
        existente.setEspecialidad(profesionalActualizado.getEspecialidad());
        existente.setTelefono(profesionalActualizado.getTelefono());
        existente.setEmail(profesionalActualizado.getEmail());
        return profesionalRepositorio.save(existente);
    }

    public void eliminarProfesional(String id) {
        ObjectId objectId = new ObjectId(id);
        if (!profesionalRepositorio.existsById(objectId)) {
            throw new IllegalArgumentException("Profesional no encontrado");
        }
        profesionalRepositorio.deleteById(objectId);
    }

    public List<Profesional> obtenerProfesionalesPorNegocio(String idNegocio) {
        return profesionalRepositorio.findByNegocioId(new ObjectId(idNegocio));
    }
}
