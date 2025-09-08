package com.itsqmet.entity;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.MongoId;

@Data
@Document
public class Permiso {
    @MongoId
    private Long id;
    private String nombre;
    private String descripcion;

}