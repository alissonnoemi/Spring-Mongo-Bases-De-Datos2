package com.itsqmet.service;

import com.itsqmet.entity.Servicio;
import com.itsqmet.entity.Negocio;
import com.itsqmet.repository.servicioRepositorio;
import com.itsqmet.repository.negocioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.bson.types.ObjectId;
import java.util.List;

@Service
public class ServicioServicio {

    @Autowired
    private servicioRepositorio servicioRepositorio;

    @Autowired
    private negocioRepositorio negocioRepositorio;

    public List<Servicio> obtenerTodosLosServicios() {
        return servicioRepositorio.findAll();
    }

    public Servicio obtenerServicioPorId(String id) {
        return servicioRepositorio.findById(new ObjectId(id)).orElse(null);
    }

    @Transactional
    public Servicio guardarServicio(Servicio servicio) {
        if (servicio.getNegocioId() == null) {
            throw new IllegalArgumentException("El negocio asociado es obligatorio.");
        }
        Negocio negocio = negocioRepositorio.findById(servicio.getNegocioId())
                .orElseThrow(() -> new IllegalArgumentException("Negocio no encontrado con ID: " + servicio.getNegocioId()));
        servicio.setNegocioId(negocio.getId());
        return servicioRepositorio.save(servicio);
    }

    @Transactional
    public Servicio actualizarServicio(String id, Servicio servicioActualizado) {
        Servicio existente = servicioRepositorio.findById(new ObjectId(id))
                .orElseThrow(() -> new IllegalArgumentException("Servicio no encontrado con ID: " + id));
        existente.setNombre(servicioActualizado.getNombre());
        existente.setPrecio(servicioActualizado.getPrecio());
        existente.setDuracionHoras(servicioActualizado.getDuracionHoras());
        if (servicioActualizado.getNegocioId() != null) {
            Negocio negocio = negocioRepositorio.findById(servicioActualizado.getNegocioId())
                    .orElseThrow(() -> new IllegalArgumentException("Negocio no encontrado con ID: " + servicioActualizado.getNegocioId()));
            existente.setNegocioId(negocio.getId());
        }
        return servicioRepositorio.save(existente);
    }

    public void eliminarServicio(String id) {
        ObjectId oid = new ObjectId(id);
        if (!servicioRepositorio.existsById(oid)) {
            throw new IllegalArgumentException("Servicio no encontrado con ID: " + id);
        }
        servicioRepositorio.deleteById(oid);
    }

    public List<Servicio> obtenerServiciosPorNegocio(String negocioId) {
        return servicioRepositorio.findByNegocioId(new ObjectId(negocioId));
    }
}
