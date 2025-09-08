package com.itsqmet.repository;

import com.itsqmet.entity.Cliente;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface clienteRepositorio extends MongoRepository<Cliente, ObjectId> {
   Optional<Cliente> findByEmail(String email);
   List<Cliente> findByNombreCompletoContainingIgnoreCase(String nombreCompleto);
}
