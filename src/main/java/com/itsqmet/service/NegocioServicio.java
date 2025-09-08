package com.itsqmet.service;

import com.itsqmet.entity.Negocio;
import com.itsqmet.entity.Profesional;
import com.itsqmet.repository.negocioRepositorio;
import com.itsqmet.repository.profesionalRepositorio;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class NegocioServicio {

    @Autowired
    private negocioRepositorio negocioRepositorio;

    @Autowired
    private profesionalRepositorio profesionalRepositorio;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<Negocio> obtenerTodosLosNegocios() {
        return negocioRepositorio.findAll();
    }

    public Optional<Negocio> obtenerNegocioPorId(String id) {
        return negocioRepositorio.findById(new ObjectId(id));
    }

    public Optional<Negocio> obtenerNegocioPorEmail(String email) {
        return negocioRepositorio.findByEmail(email);
    }

    public Optional<Negocio> obtenerNegocioPorRuc(String ruc) {
        return negocioRepositorio.findByRuc(ruc);
    }

    @Transactional
    public Negocio guardarNegocio(Negocio negocio) {
        if (negocio.getPassword() != null && !negocio.getPassword().isBlank()) {
            negocio.setPassword(passwordEncoder.encode(negocio.getPassword()));
        }
        return negocioRepositorio.save(negocio);
    }

    @Transactional
    public Negocio editarNegocio(String id, Negocio negocioActualizado) {
        Negocio existing = negocioRepositorio.findById(new ObjectId(id))
                .orElseThrow(() -> new IllegalArgumentException("Negocio no encontrado con ID: " + id));

        existing.setNombreCompleto(negocioActualizado.getNombreCompleto());
        existing.setNombreNegocio(negocioActualizado.getNombreNegocio());
        existing.setDireccion(negocioActualizado.getDireccion());
        existing.setTelefono(negocioActualizado.getTelefono());
        existing.setTipoNegocio(negocioActualizado.getTipoNegocio());

        if (negocioActualizado.getEmail() != null && !negocioActualizado.getEmail().equals(existing.getEmail())) {
            if (isEmailAlreadyRegistered(negocioActualizado.getEmail())) {
                throw new IllegalArgumentException("El nuevo email ya está registrado.");
            }
            existing.setEmail(negocioActualizado.getEmail());
        }

        if (negocioActualizado.getRuc() != null && !negocioActualizado.getRuc().equals(existing.getRuc())) {
            if (isRucAlreadyRegistered(negocioActualizado.getRuc())) {
                throw new IllegalArgumentException("El nuevo RUC ya está registrado.");
            }
            existing.setRuc(negocioActualizado.getRuc());
        }

        return negocioRepositorio.save(existing);
    }

    @Transactional
    public Profesional guardarProfesional(Profesional profesional) {
        if (profesional.getNegocioId() == null) {
            throw new IllegalArgumentException("El negocio asociado es obligatorio.");
        }
        profesional.setNegocioId(profesional.getNegocioId());
        return profesionalRepositorio.save(profesional);
    }

    @Transactional
    public void eliminarNegocio(String id) {
        ObjectId objectId = new ObjectId(id);
        if (!negocioRepositorio.existsById(objectId)) {
            throw new IllegalArgumentException("Negocio no encontrado con ID: " + id);
        }
        negocioRepositorio.deleteById(objectId);
    }

    public boolean isRucAlreadyRegistered(String ruc) {
        return negocioRepositorio.findByRuc(ruc).isPresent();
    }

    public boolean isEmailAlreadyRegistered(String email) {
        return negocioRepositorio.findByEmail(email).isPresent();
    }
}
