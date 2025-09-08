package com.itsqmet.entity;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.MongoId;

import java.math.BigDecimal;

@Document
@Data
public class Plan {
    @MongoId
    private  long id;
    private String nombre;
    private String descripcion;
    private Double precio;
}