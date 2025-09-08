package com.itsqmet.repository;

import com.itsqmet.entity.Admin;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AdminRepositorio extends MongoRepository<Admin, ObjectId> {
    Optional<Admin> findByEmail(String email);
}
