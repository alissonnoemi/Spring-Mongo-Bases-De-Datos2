package com.itsqmet.repository;

import com.itsqmet.entity.Citas;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface citasRepositorio extends MongoRepository<Citas, ObjectId> {

    List<Citas> findByClienteIdOrderByFechaHoraInicioAsc(ObjectId clienteId);
    List<Citas> findByProfesionalIdOrderByFechaHoraInicioAsc(ObjectId profesionalId);

    @Query("{ 'negocioId': ?0 }")
    List<Citas> findByNegocioIdOrderByFechaHoraInicioAsc(ObjectId negocioId);

    @Query("{ 'profesionalId': ?0, 'fechaHoraInicio': { $lte: ?2 }, 'fechaHoraFin': { $gte: ?1 } }")
    List<Citas> findConflictingAppointments(ObjectId profesionalId, LocalDateTime inicio, LocalDateTime fin);

    @Query("{ 'profesionalId': ?0, '_id': { $ne: ?3 }, 'fechaHoraInicio': { $lte: ?2 }, 'fechaHoraFin': { $gte: ?1 } }")
    List<Citas> findConflictingAppointmentsExcludingSelf(ObjectId profesionalId, LocalDateTime inicio, LocalDateTime fin, ObjectId idCitaActual);
}
