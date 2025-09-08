package com.itsqmet.repository;

import com.itsqmet.entity.Servicio;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface servicioRepositorio extends MongoRepository<Servicio, ObjectId> {
    List<Servicio> findByNegocioId(ObjectId negocioId);
}
