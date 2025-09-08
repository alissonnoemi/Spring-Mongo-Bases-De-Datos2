package com.itsqmet.repository;

import com.itsqmet.entity.Negocio;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface negocioRepositorio extends MongoRepository<Negocio, ObjectId> {
    Optional<Negocio> findByEmail(String email);
    Optional<Negocio> findByRuc(String ruc);
    List<Negocio> findByTipoNegocioContainingIgnoreCase(String tipo);
}
