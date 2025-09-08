package com.itsqmet.entity;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.*;

import java.util.List;

@Document(collection = "servicios")
public class Servicio {
    @Id
    private ObjectId id;

    @NotBlank
    private String nombre;

    @NotNull
    @Min(0)
    private Double precio;

    @NotNull
    @Min(1)
    @Max(24)
    private Long duracionHoras;

    private ObjectId negocioId;
    private List<ObjectId> citasIds;

    // Getters y setters
    public ObjectId getId() { return id; }
    public void setId(ObjectId id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }

    public Long getDuracionHoras() { return duracionHoras; }
    public void setDuracionHoras(Long duracionHoras) { this.duracionHoras = duracionHoras; }

    public ObjectId getNegocioId() { return negocioId; }
    public void setNegocioId(ObjectId negocioId) { this.negocioId = negocioId; }

    public List<ObjectId> getCitasIds() { return citasIds; }
    public void setCitasIds(List<ObjectId> citasIds) { this.citasIds = citasIds; }
}
