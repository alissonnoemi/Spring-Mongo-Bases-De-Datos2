package com.itsqmet.entity;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.util.List;

@Document(collection = "profesionales")
public class Profesional {
    @Id
    private ObjectId id;
    @NotBlank
    private String nombreCompleto;

    @NotBlank
    private String especialidad;

    @Pattern(regexp = "^[0-9]{10}$")
    private String telefono;

    @Pattern(regexp = "^[\\w.%+-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$")
    private String email;

    private ObjectId negocioId;
    private List<ObjectId> citasIds;

    // Getters y setters
    public ObjectId getId() { return id; }
    public void setId(ObjectId id) { this.id = id; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public ObjectId getNegocioId() { return negocioId; }
    public void setNegocioId(ObjectId negocioId) { this.negocioId = negocioId; }

    public List<ObjectId> getCitasIds() { return citasIds; }
    public void setCitasIds(List<ObjectId> citasIds) { this.citasIds = citasIds; }
}
