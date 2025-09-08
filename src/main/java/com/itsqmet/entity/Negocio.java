package com.itsqmet.entity;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import org.springframework.data.mongodb.core.index.Indexed;

import java.util.List;

@Document(collection = "negocios")
public class Negocio {
    @Id
    private ObjectId id;

    @NotBlank
    private String nombreCompleto;

    @NotBlank
    private String nombreNegocio;

    @NotBlank
    private String direccion;

    @NotBlank
    private String telefono;

    @NotBlank
    private String tipoNegocio;

    @Email
    @Indexed(unique = true)
    private String email;

    @NotBlank
    private String password;

    @Indexed(unique = true)
    private String ruc;

    private List<ObjectId> profesionalesIds;
    private List<ObjectId> serviciosIds;

    private ObjectId rolId;

    // Getters y Setters
    public ObjectId getId() { return id; }
    public void setId(ObjectId id) { this.id = id; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getNombreNegocio() { return nombreNegocio; }
    public void setNombreNegocio(String nombreNegocio) { this.nombreNegocio = nombreNegocio; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getTipoNegocio() { return tipoNegocio; }
    public void setTipoNegocio(String tipoNegocio) { this.tipoNegocio = tipoNegocio; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRuc() { return ruc; }
    public void setRuc(String ruc) { this.ruc = ruc; }

    public List<ObjectId> getProfesionalesIds() { return profesionalesIds; }
    public void setProfesionalesIds(List<ObjectId> profesionalesIds) { this.profesionalesIds = profesionalesIds; }

    public List<ObjectId> getServiciosIds() { return serviciosIds; }
    public void setServiciosIds(List<ObjectId> serviciosIds) { this.serviciosIds = serviciosIds; }

    public ObjectId getRolId() { return rolId; }
    public void setRolId(ObjectId rolId) { this.rolId = rolId; }
}
