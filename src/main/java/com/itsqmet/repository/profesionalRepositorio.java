package com.itsqmet.repository;

import com.itsqmet.entity.Profesional;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface profesionalRepositorio extends MongoRepository<Profesional, ObjectId> {
    List<Profesional> findByNegocioId(ObjectId negocioId);
}
