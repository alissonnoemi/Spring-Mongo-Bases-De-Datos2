package com.itsqmet.repository;

import com.itsqmet.entity.Rol;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RolRepository extends MongoRepository<Rol, ObjectId> {
    List<Rol> findByNombreContainingIgnoreCase(String nombre);
}
